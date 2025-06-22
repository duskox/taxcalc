package com.dvo.taxcalc.service;

import com.dvo.taxcalc.domain.entities.TaxPeriod;
import com.dvo.taxcalc.domain.entities.TaxRule;
import com.dvo.taxcalc.domain.entities.VehicleEntry;
import com.dvo.taxcalc.mappers.MapperComponent;
import com.dvo.taxcalc.persist.repositories.VehicleEntranceRepository;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaxCalculatorService {

    private final TaxRuleService taxRuleService;
    private final DateService dateService;
    private final VehicleEntranceRepository vehicleEntranceRepository;
    private final MapperComponent mappers;

    public TaxCalculatorService(
            TaxRuleService taxRuleService,
            DateService dateService,
            VehicleEntranceRepository vehicleEntranceRepository,
            MapperComponent mapperComponent
    ) {
        this.taxRuleService = taxRuleService;
        this.dateService = dateService;
        this.vehicleEntranceRepository = vehicleEntranceRepository;
        this.mappers = mapperComponent;
    }

    public Mono<Map<String, Map<LocalDate, Pair<Double, String>>>> calculateTax(String cityName) {
        var allEntrances = Flux.fromIterable(vehicleEntranceRepository.findAllByCityDbo_Name(cityName))
                .map(mappers.getVehicleEntryMapper()::dboToDomain);
        var taxDetails = taxRuleService.getTaxDetailsByCityName(cityName);

        return taxDetails
                .flatMap(taxRule -> allEntrances
                        .reduce(new HashMap<String, Map<LocalDateTime, Pair<Double, String>>>(),
                                (accumulator, vehicleEntry) ->
                                        processEntry(accumulator, vehicleEntry, taxRule))
                        .map(vehicleToTimestamps -> sumAndLimitDailyTaxAmounts(vehicleToTimestamps, taxRule))
                );
    }

    /**********************************************/

    private Map<String, Map<LocalDate, Pair<Double, String>>> sumAndLimitDailyTaxAmounts(
            Map<String, Map<LocalDateTime, Pair<Double, String>>> vehicleToTimestamps,
            TaxRule taxRule
    ) {
        var dailyMax = taxRule.getMaxDailyCharge();
        return vehicleToTimestamps
                .entrySet()
                .stream()
                .collect(Collectors.toMap(Map.Entry::getKey, entry -> {
                            Map<LocalDateTime, Pair<Double, String>> perTime = entry.getValue();

                            return perTime
                                    .entrySet()
                                    .stream()
                                    .collect(Collectors.groupingBy(
                                            e -> e.getKey().toLocalDate(),
                                            Collectors.collectingAndThen(
                                                    Collectors.toList(),
                                                    list -> {
                                                        double sum = list.stream()
                                                                .mapToDouble(ev -> ev.getValue().getFirst())
                                                                .sum();
                                                        String currency = list.getFirst().getValue().getSecond();
                                                        return Pair.of(Math.min(sum, dailyMax), currency);
                                                    }
                                            )
                                    ));
                        }
                ));
    }

    private HashMap<String, Map<LocalDateTime, Pair<Double, String>>> processEntry(
            HashMap<String, Map<LocalDateTime, Pair<Double, String>>> accumulator,
            VehicleEntry vehicleEntry,
            TaxRule taxRule
    ) {
        var licensePlate = vehicleEntry.getLicensePlate();
        var dateTime = vehicleEntry.getEntryTime();
        var vehicleType = vehicleEntry.getVehicleType();

        if (isVehicleExempt(vehicleType, taxRule)) {
            return accumulator;
        }

        if (isTollFreeDay(dateTime)) {
            return accumulator;
        }

        var newCharge = getTaxAmountForEntry(dateTime, taxRule);

        var licensePlateMap = accumulator.computeIfAbsent(licensePlate, k -> new HashMap<>());

        var lastEntryTime = findTimeOfEntryWithinSingleChargePeriod(licensePlateMap, dateTime, taxRule);


        if (lastEntryTime.isPresent()) {
            var freshTimeStamp = lastEntryTime.get();
            var existingCharge = licensePlateMap.get(freshTimeStamp);
            if (existingCharge.getFirst() < newCharge) {
                licensePlateMap.put(freshTimeStamp, Pair.of(newCharge, taxRule.getCurrency()));
            }
        } else {
            licensePlateMap.put(dateTime, Pair.of(newCharge, taxRule.getCurrency()));
        }

        return accumulator;
    }

    private boolean isTollFreeDay(LocalDateTime dateTime) {
        return dateService.isTollFreeDate(dateTime)
                || dateService.isPublicHoliday(dateTime)
                || dateService.isDayBeforePublicHoliday(dateTime)
                || dateService.isWeekend(dateTime);
    }

    private boolean isVehicleExempt(String vehicleType, TaxRule taxRule) {
        return taxRule.getExemptVehicleTypes().contains(vehicleType);
    }

    private double getTaxAmountForEntry(LocalDateTime dateTime, TaxRule taxRule) {
        return taxRule.getTaxPeriods()
                .stream()
                .filter(taxPeriod -> dateTime.toLocalTime().isAfter(taxPeriod.getStartTime()) &&
                        dateTime.toLocalTime().isBefore(taxPeriod.getEndTime()))
                .map(TaxPeriod::getPrice)
                .findFirst()
                .orElse(0.0);
    }

    private Optional<LocalDateTime> findTimeOfEntryWithinSingleChargePeriod(
            Map<LocalDateTime, Pair<Double, String>> licensePlateMap,
            LocalDateTime dateTime,
            TaxRule taxRule
    ) {
        return licensePlateMap
                .keySet()
                .stream()
                .filter(prev -> Duration.between(prev, dateTime).toMinutes() <= taxRule.getSingleChargeMinutes())
                .findFirst();
    }
}

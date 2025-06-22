package com.dvo.taxcalc.service;

import com.dvo.taxcalc.api.error.UnknownCity;
import com.dvo.taxcalc.api.error.UnknownTaxRule;
import com.dvo.taxcalc.domain.entities.City;
import com.dvo.taxcalc.domain.entities.TaxPeriod;
import com.dvo.taxcalc.domain.entities.TaxRule;
import com.dvo.taxcalc.mappers.MapperComponent;
import com.dvo.taxcalc.persist.entities.TaxRuleExceptionDbo;
import com.dvo.taxcalc.persist.repositories.CityRepository;
import com.dvo.taxcalc.persist.repositories.TaxPeriodRepository;
import com.dvo.taxcalc.persist.repositories.TaxRuleExceptionRepository;
import com.dvo.taxcalc.persist.repositories.TaxRuleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple4;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TaxRuleService {

    private final TaxRuleRepository taxRuleRepository;
    private final TaxPeriodRepository taxPeriodRepository;
    private final TaxRuleExceptionRepository taxRuleExceptionRepository;
    private final CityRepository cityRepository;

    private final MapperComponent mappers;

    public TaxRuleService(
            TaxRuleRepository taxRuleRepository,
            TaxPeriodRepository taxPeriodRepository,
            TaxRuleExceptionRepository taxRuleExceptionRepository,
            CityRepository cityRepository,
            MapperComponent mapperComponent) {
        this.taxRuleRepository = taxRuleRepository;
        this.taxPeriodRepository = taxPeriodRepository;
        this.taxRuleExceptionRepository = taxRuleExceptionRepository;
        this.cityRepository = cityRepository;
        this.mappers = mapperComponent;
    }

    public Mono<UUID> findTaxRuleIdByCityName(String cityName) {
        return Mono.fromCallable(() -> cityRepository.findByName(cityName))
                .map(cityDbo -> cityDbo.getTaxRuleDbo().getId())
                .switchIfEmpty(Mono.error(new UnknownTaxRule(Map.of("cityName", cityName))));
    }

    public Mono<Set<String>> findTaxExemptions(String taxRuleId) {

        var taxId = validateTaxRuleId(taxRuleId);
        if (!taxRuleRepository.existsById(taxId)) {
            throw new UnknownTaxRule(Map.of("taxRuleId", taxRuleId));
        }

        return Flux.fromIterable(taxRuleExceptionRepository.findByTaxRuleDboId(UUID.fromString(taxRuleId)))
                .map(TaxRuleExceptionDbo::getExceptionVehicleType)
                .collect(Collectors.toSet());
    }

    public Mono<TaxRule> getTaxDetailsByCityName(String cityName) {
        return findTaxRuleIdByCityName(cityName)
                .flatMap(uuid -> getTaxDetails(uuid.toString()));
    }

    public Mono<TaxRule> getTaxDetails(String taxRuleId) {
        var taxId = validateTaxRuleId(taxRuleId);
        if (!taxRuleRepository.existsById(taxId)) {
            throw new UnknownTaxRule(Map.of("taxRuleId", taxRuleId));
        }

        var cityMono = Mono.fromCallable(() -> cityRepository.findByTaxRuleDboId(taxId)
                .map(mappers.getCityMapper()::dboToDomain)
                .orElseThrow(() -> new UnknownTaxRule(Map.of("taxRuleId", taxRuleId))));

        var periods = Mono.fromCallable(() ->
                taxPeriodRepository.findByTaxRuleDboId(taxId)
                        .stream()
                        .map(mappers.getTaxPeriodMapper()::dboToDomain)
                        .collect(Collectors.toList())
        );

        var taxRuleMono = Mono.fromCallable(() ->
                taxRuleRepository.findById(taxId)
                .map(mappers.getTaxRuleMapper()::dboToDomain)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "TaxRule not found")));

        var exemptions = findTaxExemptions(taxRuleId);

        return Mono.zip(taxRuleMono, cityMono, periods, exemptions)
                .map(this::mergeTaxRuleData);
    }

    /**********************************************/

    private UUID validateTaxRuleId(String taxRuleId) {
        try {
            return UUID.fromString(taxRuleId);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid taxRuleId format");
        }
    }

    private TaxRule mergeTaxRuleData(Tuple4<TaxRule, City, List<TaxPeriod>, Set<String>> tuple) {
        var taxRule = tuple.getT1();
        var city = tuple.getT2();
        var taxPeriods = tuple.getT3();
        var exemptVehicleTypes = tuple.getT4();

        return taxRule.toBuilder()
                .city(city)
                .taxPeriods(taxPeriods)
                .exemptVehicleTypes(exemptVehicleTypes)
                .build();
    }
}

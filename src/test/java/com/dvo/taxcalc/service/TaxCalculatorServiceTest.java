package com.dvo.taxcalc.service;

import com.dvo.taxcalc.domain.entities.City;
import com.dvo.taxcalc.domain.entities.TaxPeriod;
import com.dvo.taxcalc.domain.entities.TaxRule;
import com.dvo.taxcalc.domain.entities.VehicleEntry;
import com.dvo.taxcalc.mappers.MapperComponent;
import com.dvo.taxcalc.mappers.VehicleEntryMapper;
import com.dvo.taxcalc.persist.entities.VehicleEntranceDbo;
import com.dvo.taxcalc.persist.repositories.VehicleEntranceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.util.Pair;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaxCalculatorServiceTest {

    private static final UUID CITY_ID = UUID.fromString("00000000-0000-4000-8000-000000000000");
    private static final String CITY_NAME = "mockCityName";
    private static final String LICENCE_PLATE = "mockLicencePlate";
    private static final String VEHICLE_TYPE = "mockVehicleType";
    private static final String CURRENCY = "mockCurrency";
    private static final Double ENTRY_CHARGE = 8.0;
    private static final Double MAX_DAILY_CHARGE = 20.0;
    private static final Integer MAX_MINUTES_PET_CHARGE = 60;
    private static final LocalDateTime BASE_DATE = LocalDateTime.of(2013, 5, 10, 7, 0);
    private static final LocalTime START_OF_DAY = LocalTime.of(0, 0);
    private static final LocalTime END_OF_DAY = LocalTime.of(23, 59);

    private TaxCalculatorService taxCalculatorService;

    @Mock
    TaxRuleService taxRuleService;

    @Mock
    DateService dateService;

    @Mock
    VehicleEntranceRepository vehicleEntranceRepository;

    @Mock
    VehicleEntranceDbo vehicleEntranceDbo;

    @Mock
    TaxRule taxRule;

    @Mock
    MapperComponent mapperComponent;

    @Mock
    VehicleEntryMapper vehicleEntryMapper;

    @BeforeEach
    void setUp() {
        taxCalculatorService = new TaxCalculatorService(
                taxRuleService,
                dateService,
                vehicleEntranceRepository,
                mapperComponent);
    }

    @Test
    void givenConsecutiveEntries_whenTenMinutesApart_thenValidateChargePeriod() {
        // given
        var entries = assembleVehicleEntries(getFiveEntriesTenMinutesApart());
        var allDayPeriod = TaxPeriod.builder()
                .id(UUID.randomUUID())
                .price(ENTRY_CHARGE)
                .startTime(START_OF_DAY)
                .endTime(END_OF_DAY)
                .build();
        List<VehicleEntranceDbo> mockDboList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            mockDboList.add(vehicleEntranceDbo);
        }

        when(vehicleEntranceRepository.findAllByCityDbo_Name(CITY_NAME))
                .thenReturn(mockDboList);
        when(mapperComponent.getVehicleEntryMapper())
                .thenReturn(vehicleEntryMapper);
        for (int i = 0; i < 5; i++) {
            when(vehicleEntryMapper.dboToDomain(mockDboList.get(i)))
                    .thenReturn(entries.get(i));
        }
        when(taxRuleService.getTaxDetailsByCityName(CITY_NAME))
                .thenReturn(Mono.just(taxRule));
        when(taxRule.getCurrency()).thenReturn(CURRENCY);
        when(taxRule.getSingleChargeMinutes()).thenReturn(MAX_MINUTES_PET_CHARGE);
        when(taxRule.getMaxDailyCharge()).thenReturn(MAX_DAILY_CHARGE);
        when(taxRule.getTaxPeriods()).thenReturn(List.of(allDayPeriod));

        Map<String, Map<LocalDate, Pair<Double, String>>> expected = new HashMap<>();
        Map<LocalDate, Pair<Double, String>> expectedDailyEnriesForLicensePlate = new HashMap<>();
        var expectedDailyCharge = Pair.of(ENTRY_CHARGE, CURRENCY);
        expectedDailyEnriesForLicensePlate.put(BASE_DATE.toLocalDate(), expectedDailyCharge);
        expected.put(LICENCE_PLATE, expectedDailyEnriesForLicensePlate);

        // when
        var result = taxCalculatorService.calculateTax(CITY_NAME);

        // then
        StepVerifier.create(result)
                .expectNext(expected)
                .verifyComplete();
    }

    /*************************************/

    private List<VehicleEntry> assembleVehicleEntries(List<LocalDateTime> times) {
        var city = City.builder()
                .id(CITY_ID)
                .name(CITY_NAME)
                .taxRule(taxRule)
                .build();
        List<VehicleEntry> result = new ArrayList<>();

        for (LocalDateTime ldt : times) {
            result.add(VehicleEntry.builder()
                    .city(city)
                    .licensePlate(LICENCE_PLATE)
                    .vehicleType(VEHICLE_TYPE)
                    .entryTime(ldt)
                    .build());
        }

        return result;
    }

    private List<LocalDateTime> getFiveEntriesTenMinutesApart() {
        return List.of(
                BASE_DATE,
                BASE_DATE.plusMinutes(10),
                BASE_DATE.plusMinutes(20),
                BASE_DATE.plusMinutes(30),
                BASE_DATE.plusMinutes(40)
        );
    }

}
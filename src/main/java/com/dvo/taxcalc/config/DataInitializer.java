package com.dvo.taxcalc.config;

import com.dvo.taxcalc.persist.entities.CityDbo;
import com.dvo.taxcalc.persist.entities.TaxPeriodDbo;
import com.dvo.taxcalc.persist.entities.TaxRuleDbo;
import com.dvo.taxcalc.persist.entities.TaxRuleExceptionDbo;
import com.dvo.taxcalc.persist.repositories.CityRepository;
import com.dvo.taxcalc.persist.repositories.TaxPeriodRepository;
import com.dvo.taxcalc.persist.repositories.TaxRuleExceptionRepository;
import com.dvo.taxcalc.persist.repositories.TaxRuleRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Configuration
public class DataInitializer {

    @Bean
    public ApplicationRunner loadInitialData(
            CityRepository cityRepository,
            TaxRuleRepository taxRuleRepository,
            TaxPeriodRepository taxPeriodRepository,
            TaxRuleExceptionRepository repository
    ) {
        return args -> {
            CityDbo gothenburg = cityRepository.findByName("Gothenburg");
            if (gothenburg == null) {
                gothenburg = new CityDbo();
                gothenburg.setId(UUID.fromString("00000000-0000-0000-0000-000000000010"));
                gothenburg.setName("Gothenburg");
                cityRepository.save(gothenburg);
            }

            TaxRuleDbo taxRule = taxRuleRepository.findByCity(gothenburg);
            if (taxRule == null) {
                taxRule = TaxRuleDbo.builder()
                        .id(UUID.fromString("00000000-0000-0000-0000-000000000001"))
                        .city(gothenburg)
                        .singleChargeMinutes(60)
                        .maxDailyTaxAmount(60.0)
                        .taxCurrency("SEK")
                        .build();
                taxRuleRepository.save(taxRule);
            }

            List<TaxPeriodDbo> periods = List.of(
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(6, 0)).endTime(LocalTime.of(6, 29)).price(8.0).build(),
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(6, 30)).endTime(LocalTime.of(6, 59)).price(13.0).build(),
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(7, 0)).endTime(LocalTime.of(7, 59)).price(18.0).build(),
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(8, 0)).endTime(LocalTime.of(8, 29)).price(13.0).build(),
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(8, 30)).endTime(LocalTime.of(14, 59)).price(8.0).build(),
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(15, 0)).endTime(LocalTime.of(15, 29)).price(13.0).build(),
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(15, 30)).endTime(LocalTime.of(16, 59)).price(18.0).build(),
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(17, 0)).endTime(LocalTime.of(17, 59)).price(13.0).build(),
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(18, 0)).endTime(LocalTime.of(18, 29)).price(8.0).build(),
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(18, 30)).endTime(LocalTime.of(23, 59)).price(0.0).build(),
                    TaxPeriodDbo.builder().id(UUID.randomUUID()).taxRuleDbo(taxRule).startTime(LocalTime.of(0, 0)).endTime(LocalTime.of(5, 59)).price(0.0).build()
            );
            for (TaxPeriodDbo period : periods) {
                taxPeriodRepository.save(period);
            }

            List<String> initialTypes = List.of(
                    "EMERGENCY",
                    "BUS",
                    "DIPLOMAT",
                    "MOTORCYCLE",
                    "MILITARY",
                    "FOREIGN",
                    "BONUS");
            for (String type : initialTypes) {
                if (repository.findByExceptionVehicleType(type) == null) {
                    TaxRuleExceptionDbo dbo = TaxRuleExceptionDbo
                            .builder()
                            .id(UUID.randomUUID())
                            .exceptionVehicleType(type)
                            .taxRuleDbo(taxRule)
                            .build();
                    repository.save(dbo);
                }
            }
        };
    }
}

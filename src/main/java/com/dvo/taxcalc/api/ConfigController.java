package com.dvo.taxcalc.api;

import com.dvo.taxcalc.api.dtos.ExemptVehicleTypeDto;
import com.dvo.taxcalc.api.dtos.TaxRuleDto;
import com.dvo.taxcalc.domain.TaxRuleService;
import com.dvo.taxcalc.domain.mappers.MapperComponent;
import com.dvo.taxcalc.persist.repositories.CityRepository;
import com.dvo.taxcalc.persist.repositories.TaxPeriodRepository;
import com.dvo.taxcalc.persist.repositories.TaxRuleRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/config")
public class ConfigController {

    private final TaxRuleRepository taxRuleRepository;
    private final TaxPeriodRepository taxPeriodRepository;
    private final CityRepository cityRepository;

    private final TaxRuleService taxRuleService;

    private final MapperComponent mappers;

    public ConfigController(
            TaxRuleRepository taxRuleRepository,
            TaxPeriodRepository taxPeriodRepository,
            TaxRuleService taxRuleService,
            CityRepository cityRepository,
            MapperComponent mapperComponent
    ) {
        this.taxRuleRepository = taxRuleRepository;
        this.taxPeriodRepository = taxPeriodRepository;
        this.taxRuleService = taxRuleService;
        this.cityRepository = cityRepository;
        this.mappers = mapperComponent;

    }

    @GetMapping("/exempted-vehicle-types")
    public Mono<ExemptVehicleTypeDto> getExemptedVehicleTypes(@RequestParam String taxRuleId) {
        return taxRuleService.findTaxExemptions(taxRuleId)
                .map(exemptions -> ExemptVehicleTypeDto.builder()
                        .exemptions(exemptions)
                        .taxRuleId(taxRuleId)
                        .build());
    }

    @GetMapping("/tax-rule")
    public Mono<TaxRuleDto> getTaxRule(@RequestParam String taxRuleId) {
        return taxRuleService.getTaxDetails(taxRuleId)
                .map(mappers.getTaxRuleMapper()::toDto);
    }
}

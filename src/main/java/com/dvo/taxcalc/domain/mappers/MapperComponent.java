package com.dvo.taxcalc.domain.mappers;

import lombok.Getter;
import org.springframework.stereotype.Component;

@Component
@Getter
public class MapperComponent {

    private final CityMapper cityMapper;
    private final TaxPeriodMapper taxPeriodMapper;
    private final TaxRuleMapper taxRuleMapper;

    public MapperComponent(
            CityMapper cityMapper,
            TaxPeriodMapper taxPeriodMapper,
            TaxRuleMapper taxRuleMapper) {
        this.cityMapper = cityMapper;
        this.taxPeriodMapper = taxPeriodMapper;
        this.taxRuleMapper = taxRuleMapper;
    }
}

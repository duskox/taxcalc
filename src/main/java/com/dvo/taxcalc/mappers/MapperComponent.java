package com.dvo.taxcalc.mappers;

import lombok.Getter;
import org.springframework.stereotype.Component;

@Component
@Getter
public class MapperComponent {

    private final CityMapper cityMapper;
    private final TaxPeriodMapper taxPeriodMapper;
    private final TaxRuleMapper taxRuleMapper;
    private final VehicleEntryMapper vehicleEntryMapper;

    /**
     * Constructor for MapperComponent that initializes all mappers.
     * Please add new mappers in alphabetical order to maintain order.
     */
    public MapperComponent(
            CityMapper cityMapper,
            TaxPeriodMapper taxPeriodMapper,
            TaxRuleMapper taxRuleMapper,
            VehicleEntryMapper vehicleEntryMapper) {
        this.cityMapper = cityMapper;
        this.taxPeriodMapper = taxPeriodMapper;
        this.taxRuleMapper = taxRuleMapper;
        this.vehicleEntryMapper = vehicleEntryMapper;
    }
}

package com.dvo.taxcalc.domain;

import java.time.LocalDateTime;
import java.util.List;

public class TaxCalculatorService {

    private final TaxRuleService taxRuleService;
    private final DateService dateService;

    public TaxCalculatorService(
            TaxRuleService taxRuleService,
            DateService dateService
    ) {
        this.taxRuleService = taxRuleService;
        this.dateService = dateService;
    }

    public int calculateTax(String cityName, String vehicleType, List<LocalDateTime> timestamps) {
        // Logic to orchestrate the components
        return 0;
    }
}

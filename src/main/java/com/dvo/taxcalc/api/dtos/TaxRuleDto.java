package com.dvo.taxcalc.api.dtos;

import lombok.Builder;
import lombok.Value;

import java.util.List;
import java.util.Set;

@Value
@Builder
public class TaxRuleDto {
    String id;
    String city;
    Integer singleChargeMinutes;
    Double maxDailyTaxAmount;
    String taxCurrency;
    List<TaxPeriodDto> periods;
    Set<String> exemptVehicleTypes;
}

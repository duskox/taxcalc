package com.dvo.taxcalc.domain.entities;

import lombok.Builder;
import lombok.Value;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Value
@Builder(toBuilder = true)
public class TaxRule {
    UUID id;
    Integer singleChargeMinutes;
    Double maxDailyCharge;
    String currency;
    List<TaxPeriod> taxPeriods;
    Set<String> exemptVehicleTypes;
    City city;
}

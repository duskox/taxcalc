package com.dvo.taxcalc.api.dtos;

import lombok.Builder;
import lombok.Value;

import java.util.Set;

@Value
@Builder
public class ExemptVehicleTypeDto {
    Set<String> exemptions;
    String taxRuleId;
}

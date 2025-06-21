package com.dvo.taxcalc.api.dtos;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CityDto {
    String id;
    String name;
    TaxRuleDto taxRule;
}

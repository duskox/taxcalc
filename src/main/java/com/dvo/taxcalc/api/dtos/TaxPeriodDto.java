package com.dvo.taxcalc.api.dtos;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class TaxPeriodDto {
    String id;
    String startTime;
    String endTime;
    Double price;
}

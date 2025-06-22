package com.dvo.taxcalc.api.dtos;

import lombok.Builder;
import lombok.Value;

import java.util.List;

@Value
@Builder
public class ChargeTaxDto {
    private String licensePlate;
    private List<DailyChargeDto> dailyCharges;
}

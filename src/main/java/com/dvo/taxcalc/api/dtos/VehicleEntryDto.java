package com.dvo.taxcalc.api.dtos;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class VehicleEntryDto {
    String licensePlate;
    String vehicleType;
    String cityName;
    LocalDateTime entryTime;
}

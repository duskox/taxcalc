package com.dvo.taxcalc.api.dtos;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class VehicleEntranceDto {
    String id;
    String licensePlate;
    String vehicleType;
    String cityName;
    String entryTime;
}

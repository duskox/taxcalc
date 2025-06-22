package com.dvo.taxcalc.domain.entities;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class VehicleEntry {
    String licensePlate;
    String vehicleType;
    City city;
    LocalDateTime entryTime;
}

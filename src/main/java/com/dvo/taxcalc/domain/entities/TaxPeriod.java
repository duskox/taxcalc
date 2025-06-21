package com.dvo.taxcalc.domain.entities;

import lombok.Builder;
import lombok.Value;

import java.time.LocalTime;
import java.util.UUID;

@Value
@Builder(toBuilder = true)
public class TaxPeriod {
    UUID id;
    LocalTime startTime;
    LocalTime endTime;
    Double price;
}

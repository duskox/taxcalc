package com.dvo.taxcalc.domain.entities;

import lombok.Builder;
import lombok.Value;

import java.util.UUID;

@Value
@Builder(toBuilder = true)
public class City {
    UUID id;
    String name;
    TaxRule taxRule;
}

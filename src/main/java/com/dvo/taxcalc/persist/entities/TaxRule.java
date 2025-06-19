package com.dvo.taxcalc.persist.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.UUID;

@Entity
public class TaxRule {

    @Id
    UUID id;

    @ManyToOne
    @JoinColumn(name = "city_id", nullable = false)
    City city;

    Integer singleChargeMinutes;

    Double taxAmount;

    String taxCurrency;
}

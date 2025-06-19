package com.dvo.taxcalc.persist.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.UUID;

@Entity
public class TaxRuleException {

    @Id
    UUID id;

    @ManyToOne
    @JoinColumn(name = "tax_rule_id", nullable = false)
    private TaxRule taxRule;

    @Column(name = "exception_vehicle_type", nullable = false)
    String exceptionVehicleType;


}

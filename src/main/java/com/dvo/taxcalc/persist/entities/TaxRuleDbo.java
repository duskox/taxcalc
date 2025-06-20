package com.dvo.taxcalc.persist.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "tax_rules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaxRuleDbo {

    @Id
    UUID id;

    @ManyToOne
    @JoinColumn(name = "city_id", nullable = false)
    CityDbo city;

    Integer singleChargeMinutes;

    Double maxDailyTaxAmount;

    String taxCurrency;
}

package com.dvo.taxcalc.persist.entities;

import jakarta.persistence.Column;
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
@Table(name = "cities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CityDbo {

    @Id
    UUID id;

    @Column(nullable = false)
    String name;

    @ManyToOne
    @JoinColumn(name = "tax_rule_id", nullable = false)
    TaxRuleDbo taxRuleDbo;
}

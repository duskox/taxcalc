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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "vehicle_tax_invoices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleTaxInvoiceDbo {

    @Id
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "vehicle_license_plate", nullable = false)
    private VehicleDbo vehicleDbo;

    @ManyToOne
    @JoinColumn(name = "city_id", nullable = false)
    private CityDbo cityDbo;

    @Column(name = "tax_amount", nullable = false)
    private BigDecimal taxAmount;

    @Column(name = "tax_currency", nullable = false)
    private String taxCurrency;

    @Column(name = "day_of_tax", nullable = false)
    private LocalDate dayOfTax;
}

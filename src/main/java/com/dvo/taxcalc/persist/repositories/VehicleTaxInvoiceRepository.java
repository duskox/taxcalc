package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.VehicleTaxInvoiceDbo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VehicleTaxInvoiceRepository extends JpaRepository<VehicleTaxInvoiceDbo, UUID> {
}

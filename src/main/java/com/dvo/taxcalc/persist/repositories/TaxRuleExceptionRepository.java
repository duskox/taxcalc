package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.TaxRuleExceptionDbo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TaxRuleExceptionRepository extends JpaRepository<TaxRuleExceptionDbo, UUID> {
    TaxRuleExceptionDbo findByExceptionVehicleType(String exceptionVehicleType);
    List<TaxRuleExceptionDbo> findByTaxRuleDboId(UUID taxRuleId);
}

package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.TaxPeriodDbo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TaxPeriodRepository extends JpaRepository<TaxPeriodDbo, UUID> {
    List<TaxPeriodDbo> findByTaxRuleDboId(UUID taxRuleId);
}

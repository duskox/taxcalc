package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.TaxRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaxRuleRepository extends JpaRepository<UUID, TaxRule> {
}

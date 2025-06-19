package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.TaxRuleException;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaxRuleExceptionRepository extends JpaRepository<UUID, TaxRuleException> {
}

package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.CityDbo;
import com.dvo.taxcalc.persist.entities.TaxRuleDbo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaxRuleRepository extends JpaRepository<TaxRuleDbo, UUID> {
    TaxRuleDbo findByCity(CityDbo city);
}

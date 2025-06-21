package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.CityDbo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CityRepository extends JpaRepository<CityDbo, UUID> {
    CityDbo findByName(String name);
    Optional<CityDbo> findByTaxRuleDboId(UUID taxRuleId);
}

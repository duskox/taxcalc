package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.TaxPeriod;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaxPeriodRepository extends JpaRepository<UUID, TaxPeriod> {
}

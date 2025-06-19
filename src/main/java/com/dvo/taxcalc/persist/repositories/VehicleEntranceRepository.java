package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.VehicleEntranceDbo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VehicleEntranceRepository extends JpaRepository<VehicleEntranceDbo, UUID> {
}

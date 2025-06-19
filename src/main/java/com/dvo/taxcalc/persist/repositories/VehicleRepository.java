package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.VehicleDbo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<VehicleDbo, String> {
}

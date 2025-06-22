package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.VehicleEntranceDbo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface VehicleEntranceRepository extends JpaRepository<VehicleEntranceDbo, UUID> {
    List<VehicleEntranceDbo> findAllByEntranceTimeBetween(LocalDateTime startTimestamp, LocalDateTime endTimestamp);
    List<VehicleEntranceDbo> findAllByCityDbo_Name(String cityName);
}

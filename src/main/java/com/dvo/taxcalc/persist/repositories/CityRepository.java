package com.dvo.taxcalc.persist.repositories;

import com.dvo.taxcalc.persist.entities.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CityRepository extends JpaRepository<UUID, City> {
}

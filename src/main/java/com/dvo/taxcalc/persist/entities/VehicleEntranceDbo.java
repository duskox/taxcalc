package com.dvo.taxcalc.persist.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "vehicle_entrances")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleEntranceDbo {

    @Id
    private UUID id; // synthetic ID, since table had no PK defined

    @ManyToOne
    @JoinColumn(name = "license_plate", nullable = false)
    private VehicleDbo vehicleDbo;

    @ManyToOne
    @JoinColumn(name = "city_id", nullable = false)
    private CityDbo cityDbo;

    @Column(name = "entrance_time", nullable = false)
    private LocalDateTime entranceTime;

    @Column(name = "vehicle_type", nullable = false)
    private String vehicleType;
}

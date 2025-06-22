package com.dvo.taxcalc.domain;

import com.dvo.taxcalc.persist.repositories.VehicleEntranceRepository;
import com.dvo.taxcalc.persist.repositories.VehicleTaxInvoiceRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class VehicleRegistrationService {

    private final VehicleEntranceRepository vehicleEntranceRepository;
    private final VehicleTaxInvoiceRepository vehicleTaxInvoiceRepository;

    public VehicleRegistrationService(
            VehicleEntranceRepository vehicleEntranceRepository,
            VehicleTaxInvoiceRepository vehicleTaxInvoiceRepository) {
        this.vehicleEntranceRepository = vehicleEntranceRepository;
        this.vehicleTaxInvoiceRepository = vehicleTaxInvoiceRepository;
    }

    public Mono<Void> registerVehicleEntrance(String licensePlate,
                                              LocalDateTime entryTime,
                                              String city,
                                              String vehicleType) {
        return Mono.empty();
    }
}

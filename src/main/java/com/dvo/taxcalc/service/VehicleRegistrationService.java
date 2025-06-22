package com.dvo.taxcalc.service;

import com.dvo.taxcalc.api.dtos.VehicleEntranceDto;
import com.dvo.taxcalc.api.error.UnknownCity;
import com.dvo.taxcalc.api.error.UnknownTaxRule;
import com.dvo.taxcalc.persist.entities.CityDbo;
import com.dvo.taxcalc.persist.entities.TaxRuleDbo;
import com.dvo.taxcalc.persist.entities.VehicleEntranceDbo;
import com.dvo.taxcalc.persist.repositories.CityRepository;
import com.dvo.taxcalc.persist.repositories.VehicleEntranceRepository;
import com.dvo.taxcalc.persist.repositories.VehicleTaxInvoiceRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class VehicleRegistrationService {

    private final VehicleEntranceRepository vehicleEntranceRepository;
    private final VehicleTaxInvoiceRepository vehicleTaxInvoiceRepository;
    private final CityRepository cityRepository;

    public VehicleRegistrationService(
            VehicleEntranceRepository vehicleEntranceRepository,
            VehicleTaxInvoiceRepository vehicleTaxInvoiceRepository,
            CityRepository cityRepository) {
        this.vehicleEntranceRepository = vehicleEntranceRepository;
        this.vehicleTaxInvoiceRepository = vehicleTaxInvoiceRepository;
        this.cityRepository = cityRepository;
    }

    public Mono<Void> registerVehicleEntrance(String licensePlate,
                                              LocalDateTime entryTime,
                                              String cityName,
                                              String vehicleType) {

        return findCityByName(cityName)
                .flatMap(cityDbo -> storeVehicleEntrance(licensePlate, entryTime, cityDbo, vehicleType))
                .then(Mono.empty());
    }

    public Mono<List<VehicleEntranceDto>> getVehicleEntrances() {
        return Mono.fromCallable(vehicleEntranceRepository::findAll)
                .flatMapMany(Flux::fromIterable)
                .map(vehicleEntrance -> VehicleEntranceDto.builder()
                        .id(vehicleEntrance.getId().toString())
                        .licensePlate(vehicleEntrance.getLicensePlate())
                        .vehicleType(vehicleEntrance.getVehicleType())
                        .entryTime(vehicleEntrance.getEntranceTime().toString())
                        .cityName(vehicleEntrance.getCityDbo().getName())
                        .build())
                .collectList();
    }

    /**************************************/

    private Mono<VehicleEntranceDbo> storeVehicleEntrance(
            String licensePlate,
            LocalDateTime entryTime,
            CityDbo cityDbo,
            String vehicleType) {
        VehicleEntranceDbo vehicleEntrance = VehicleEntranceDbo.builder()
                .id(UUID.randomUUID())
                .entranceTime(entryTime)
                .licensePlate(licensePlate)
                .vehicleType(vehicleType)
                .cityDbo(cityDbo)
                .build();
        return Mono.fromCallable(() -> vehicleEntranceRepository.save(vehicleEntrance));
    }

    private Mono<CityDbo> findCityByName(String cityName) {
        return Mono.fromCallable(() -> cityRepository.findByName(cityName))
                .switchIfEmpty(Mono.error(new UnknownCity(cityName)));
    }
}

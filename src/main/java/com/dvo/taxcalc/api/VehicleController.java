package com.dvo.taxcalc.api;

import com.dvo.taxcalc.api.dtos.VehicleEntranceDto;
import com.dvo.taxcalc.api.dtos.VehicleEntryDto;
import com.dvo.taxcalc.service.VehicleRegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleRegistrationService vehicleRegistrationService;

    public VehicleController(VehicleRegistrationService vehicleRegistrationService) {
        this.vehicleRegistrationService = vehicleRegistrationService;
    }

    @PostMapping("/entrances")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Void> createVehicleEntry(@RequestBody VehicleEntryDto vehicleEntryDto) {
        return vehicleRegistrationService.registerVehicleEntrance(
                vehicleEntryDto.getLicensePlate(),
                vehicleEntryDto.getEntryTime(),
                vehicleEntryDto.getCityName(),
                vehicleEntryDto.getVehicleType()
        );
    }

    @GetMapping("/entrances")
    public Mono<List<VehicleEntranceDto>> getVehicleEntrances() {
        return vehicleRegistrationService.getVehicleEntrances();
    }
}

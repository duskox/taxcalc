package com.dvo.taxcalc.api;

import com.dvo.taxcalc.api.dtos.VehicleEntryDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    @PostMapping
    public String createVehicleEntry(@RequestBody VehicleEntryDto vehicleEntryDto) {

        return "Vehicle registered successfully";
    }
}

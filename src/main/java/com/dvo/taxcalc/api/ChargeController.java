package com.dvo.taxcalc.api;

import com.dvo.taxcalc.api.dtos.ChargeTaxDto;
import com.dvo.taxcalc.api.dtos.DailyChargeDto;
import com.dvo.taxcalc.service.TaxCalculatorService;
import org.springframework.data.util.Pair;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/charges")
public class ChargeController {

    private final TaxCalculatorService taxCalculatorService;

    public ChargeController(TaxCalculatorService taxCalculatorService) {
        this.taxCalculatorService = taxCalculatorService;
    }

    @GetMapping("/cities")
    public Mono<List<ChargeTaxDto>> getChargesByCity(@RequestParam String cityName) {
        return taxCalculatorService.calculateTax(cityName)
                .map(this::mapToChargeTaxDto);
    }

    private List<ChargeTaxDto> mapToChargeTaxDto(Map<String, Map<LocalDate, Pair<Double, String>>> input) {
        return input.entrySet().stream()
                .map(entry -> ChargeTaxDto.builder()
                        .licensePlate(entry.getKey())
                        .dailyCharges(
                                entry.getValue().entrySet().stream()
                                        .map(daily -> DailyChargeDto.builder()
                                                .date(daily.getKey())
                                                .chargeAmount(daily.getValue().getFirst())
                                                .currency(daily.getValue().getSecond())
                                                .build())
                                        .collect(Collectors.toList())
                        )
                        .build())
                .collect(Collectors.toList());
    }
}

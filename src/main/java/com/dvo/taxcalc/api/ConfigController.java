package com.dvo.taxcalc.api;

import com.dvo.taxcalc.api.dtos.ExemptVehicleTypeDto;
import com.dvo.taxcalc.api.error.UnknownTaxRule;
import com.dvo.taxcalc.persist.entities.TaxRuleExceptionDbo;
import com.dvo.taxcalc.persist.repositories.TaxRuleExceptionRepository;
import com.dvo.taxcalc.persist.repositories.TaxRuleRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/config")
public class ConfigController {

    private final TaxRuleExceptionRepository taxRuleExceptionRepository;
    private final TaxRuleRepository taxRuleRepository;

    public ConfigController(
            TaxRuleRepository taxRuleRepository,
            TaxRuleExceptionRepository taxRuleExceptionRepository
    ) {
        this.taxRuleRepository = taxRuleRepository;
        this.taxRuleExceptionRepository = taxRuleExceptionRepository;
    }

    @GetMapping("/exempted-vehicle-types")
    public Mono<ExemptVehicleTypeDto> getExemptedVehicleTypes(@RequestParam String taxRuleId) {
        UUID uuid;
        try {
            uuid = UUID.fromString(taxRuleId);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid taxRuleId format");
        }

        if (!taxRuleRepository.existsById(uuid)) {
            throw new UnknownTaxRule(Map.of("taxRuleId", taxRuleId));
        }

        return Flux.fromIterable(taxRuleExceptionRepository.findByTaxRuleDboId(UUID.fromString(taxRuleId)))
                .map(TaxRuleExceptionDbo::getExceptionVehicleType)
                .collect(Collectors.toSet())
                .map(exemptions -> {
                    return ExemptVehicleTypeDto.builder()
                            .exemptions(exemptions)
                            .taxRuleId(taxRuleId)
                            .build();
                });
    }
}

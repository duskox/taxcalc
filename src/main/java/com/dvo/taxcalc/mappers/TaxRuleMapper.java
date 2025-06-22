package com.dvo.taxcalc.domain.mappers;

import com.dvo.taxcalc.api.dtos.TaxRuleDto;
import com.dvo.taxcalc.domain.entities.TaxRule;
import com.dvo.taxcalc.persist.entities.TaxRuleDbo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {TaxPeriodMapper.class, CityMapper.class})
public interface TaxRuleMapper {
    @Mapping(target = "taxPeriods", ignore = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "singleChargeMinutes", source = "singleChargeMinutes")
    @Mapping(target = "maxDailyCharge", source = "maxDailyTaxAmount")
    @Mapping(target = "currency", source = "taxCurrency")
    @Mapping(target = "exemptVehicleTypes", ignore = true)
    TaxRule dboToDomain(TaxRuleDbo dbo);

    @Mapping(target = "id", expression = "java(taxRule.getId().toString())")
    @Mapping(target = "city", expression = "java(taxRule.getCity() != null ? taxRule.getCity().getName() : null)")
    @Mapping(target = "singleChargeMinutes", source = "singleChargeMinutes")
    @Mapping(target = "maxDailyTaxAmount", source = "maxDailyCharge")
    @Mapping(target = "taxCurrency", source = "currency")
    @Mapping(target = "periods", source = "taxPeriods")
    @Mapping(target = "exemptVehicleTypes", source = "exemptVehicleTypes")
    TaxRuleDto toDto(TaxRule taxRule);
}

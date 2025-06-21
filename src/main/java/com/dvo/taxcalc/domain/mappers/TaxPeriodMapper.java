package com.dvo.taxcalc.domain.mappers;

import com.dvo.taxcalc.api.dtos.TaxPeriodDto;
import com.dvo.taxcalc.domain.entities.TaxPeriod;
import com.dvo.taxcalc.persist.entities.TaxPeriodDbo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaxPeriodMapper {
    @Mapping(target = "id", source = "id")
    @Mapping(target = "startTime", source = "startTime")
    @Mapping(target = "endTime", source = "endTime")
    @Mapping(target = "price", source = "price")
    TaxPeriod dboToDomain(TaxPeriodDbo dbo);

    @Mapping(target = "id", expression = "java(period.getId().toString())")
    @Mapping(target = "startTime", expression = "java(period.getStartTime().toString())")
    @Mapping(target = "endTime", expression = "java(period.getEndTime().toString())")
    TaxPeriodDto toDto(TaxPeriod period);
}

package com.dvo.taxcalc.domain.mappers;

import com.dvo.taxcalc.domain.entities.City;
import com.dvo.taxcalc.persist.entities.CityDbo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CityMapper {
    @Mapping(target = "taxRule", ignore = true)
    City dboToDomain(CityDbo dbo);
}

package com.dvo.taxcalc.mappers;

import com.dvo.taxcalc.domain.entities.VehicleEntry;
import com.dvo.taxcalc.persist.entities.VehicleEntranceDbo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CityMapper.class})
public interface VehicleEntryMapper {
    @Mapping(source = "entranceTime", target = "entryTime")
    @Mapping(source = "cityDbo", target = "city")
    VehicleEntry dboToDomain(VehicleEntranceDbo dbo);
}

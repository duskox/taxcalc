package com.dvo.taxcalc.domain.mappers;

import com.dvo.taxcalc.api.dtos.TaxPeriodDto;
import com.dvo.taxcalc.domain.entities.TaxPeriod;
import com.dvo.taxcalc.mappers.TaxPeriodMapper;
import com.dvo.taxcalc.persist.entities.TaxPeriodDbo;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class TaxPeriodMapperTest {
    private final TaxPeriodMapper mapper = org.mapstruct.factory.Mappers.getMapper(TaxPeriodMapper.class);

    @Test
    void shouldMapDboToDomain() {
        TaxPeriodDbo dbo = TaxPeriodDbo.builder()
                .id(UUID.randomUUID())
                .startTime(LocalTime.of(8, 0))
                .endTime(LocalTime.of(18, 0))
                .price(100.0)
                .build();

        TaxPeriod domain = mapper.dboToDomain(dbo);

        assertThat(domain.getId()).isEqualTo(dbo.getId());
        assertThat(domain.getStartTime()).isEqualTo(dbo.getStartTime());
        assertThat(domain.getEndTime()).isEqualTo(dbo.getEndTime());
        assertThat(domain.getPrice()).isEqualTo(dbo.getPrice());
    }

    @Test
    void shouldMapDomainToDto() {
        TaxPeriod domain = TaxPeriod.builder()
                .id(UUID.randomUUID())
                .startTime(LocalTime.of(8, 0))
                .endTime(LocalTime.of(18, 0))
                .price(100.0)
                .build();

        TaxPeriodDto dto = mapper.toDto(domain);

        assertThat(dto.getId()).isEqualTo(domain.getId().toString());
        assertThat(dto.getStartTime()).isEqualTo(domain.getStartTime().toString());
        assertThat(dto.getEndTime()).isEqualTo(domain.getEndTime().toString());
        assertThat(dto.getPrice()).isEqualTo(domain.getPrice());
    }
}
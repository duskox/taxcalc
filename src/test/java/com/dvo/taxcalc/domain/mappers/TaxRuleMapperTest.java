package com.dvo.taxcalc.domain.mappers;

import com.dvo.taxcalc.api.dtos.TaxRuleDto;
import com.dvo.taxcalc.domain.entities.TaxPeriod;
import com.dvo.taxcalc.domain.entities.TaxRule;
import com.dvo.taxcalc.mappers.TaxPeriodMapper;
import com.dvo.taxcalc.mappers.TaxRuleMapper;
import com.dvo.taxcalc.persist.entities.TaxRuleDbo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.lang.reflect.Field;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class TaxRuleMapperTest {

    private static final Integer MINUTES = 60;
    private static final Double MAX_DAILY_TAX_AMOUNT = 200.0;
    private static final String CURRENCY = "EUR";

    private TaxRuleMapper mapper;
    private TaxPeriodMapper periodMapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(TaxRuleMapper.class);

        try {
            periodMapper = Mappers.getMapper(TaxPeriodMapper.class);
            Field field = mapper.getClass().getDeclaredField("taxPeriodMapper");
            field.setAccessible(true);
            field.set(mapper, periodMapper);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void shouldMapDboToDomain() {
        // given
        UUID testId = UUID.randomUUID();
        TaxRuleDbo dbo = TaxRuleDbo.builder()
                .id(testId)
                .singleChargeMinutes(MINUTES)
                .maxDailyTaxAmount(MAX_DAILY_TAX_AMOUNT)
                .taxCurrency(CURRENCY)
                .build();

        // when
        TaxRule domain = mapper.dboToDomain(dbo);

        // then
        assertThat(domain.getId()).isEqualTo(testId);
        assertThat(domain.getSingleChargeMinutes()).isEqualTo(MINUTES);
        assertThat(domain.getMaxDailyCharge()).isEqualTo(MAX_DAILY_TAX_AMOUNT);
        assertThat(domain.getCurrency()).isEqualTo(CURRENCY);
    }

    @Test
    void shouldMapDomainToDto() {
        // given
        UUID taxRuleId = UUID.fromString("00000000-0000-0000-0000-000000000001");

        TaxPeriod period = TaxPeriod.builder()
                .id(UUID.randomUUID())
                .startTime(LocalTime.of(8, 0))
                .endTime(LocalTime.of(18, 0))
                .price(100.0)
                .build();

        TaxRule taxRule = TaxRule.builder()
                .id(taxRuleId)
                .singleChargeMinutes(30)
                .maxDailyCharge(500.0)
                .currency("USD")
                .taxPeriods(List.of(period))
                .exemptVehicleTypes(Set.of("Emergency"))
                .build();

        // when
        TaxRuleDto dto = mapper.toDto(taxRule);

        // then
        assertThat(dto.getId()).isEqualTo(taxRuleId.toString());
        assertThat(dto.getSingleChargeMinutes()).isEqualTo(30);
        assertThat(dto.getMaxDailyTaxAmount()).isEqualTo(500.0);
        assertThat(dto.getTaxCurrency()).isEqualTo("USD");
        assertThat(dto.getPeriods()).hasSize(1);
    }
}
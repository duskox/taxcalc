package com.dvo.taxcalc.domain;

import com.dvo.taxcalc.service.DateService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DateServiceTest {

    private DateService dateService;

    @BeforeEach
    void setUp() {
        dateService = new DateService();
    }

    @Test
    void givenValidDates_whenCheckingIfWeekend_returnCorrectResults() {
        // given
        var monday = LocalDateTime.of(2023, 10, 16, 10, 0).toLocalDate();
        var sunday = LocalDateTime.of(2023, 10, 15, 10, 0).toLocalDate();
        var saturday = LocalDateTime.of(2023, 10, 14, 10, 0).toLocalDate();

        // when & then
        assertTrue(dateService.isWeekend(sunday));
        assertTrue(dateService.isWeekend(saturday));
        assertFalse(dateService.isWeekend(monday));
    }

    @Test
    void givenPublicHolidayDates_whenCheckingIsPublicHoliday_returnTrue() {
        assertTrue(dateService.isPublicHoliday(DateService.CHRISTMAS_DAY));
        assertTrue(dateService.isPublicHoliday(DateService.NEW_YEARS_DAY));
        assertTrue(dateService.isPublicHoliday(DateService.LABOR_DAY));
    }

    @Test
    void givenNonHolidayDate_whenCheckingIsPublicHoliday_returnFalse() {
        var randomDate = LocalDate.of(2013, 6, 15);
        assertFalse(dateService.isPublicHoliday(randomDate));
    }

    @Test
    void givenDayBeforePublicHoliday_whenCheckingIsDayBeforePublicHoliday_returnTrue() {
        assertTrue(dateService.isDayBeforePublicHoliday(DateService.CHRISTMAS_DAY.minusDays(1)));
        assertTrue(dateService.isDayBeforePublicHoliday(DateService.NEW_YEARS_DAY.minusDays(1)));
        assertTrue(dateService.isDayBeforePublicHoliday(DateService.LABOR_DAY.minusDays(1)));
        assertFalse(dateService.isDayBeforePublicHoliday(DateService.LABOR_DAY.minusDays(2)));
    }

    @Test
    void givenNotDayBeforePublicHoliday_whenCheckingIsDayBeforePublicHoliday_returnFalse() {
        var randomDate = LocalDate.of(2013, 6, 14);
        assertFalse(dateService.isDayBeforePublicHoliday(randomDate));
    }

    @Test
    void givenDateInJuly2013_whenCheckingIsTollFreeDate_returnTrue() {
        var midJuly = LocalDateTime.of(2013, 7, 15, 12, 0);
        assertTrue(dateService.isTollFreeDate(midJuly));
    }

    @Test
    void givenDateOutsideJuly2013_whenCheckingIsTollFreeDate_returnFalse() {
        var june = LocalDateTime.of(2013, 6, 30, 23, 59);
        var august = LocalDateTime.of(2013, 8, 1, 0, 0);
        assertFalse(dateService.isTollFreeDate(june));
        assertFalse(dateService.isTollFreeDate(august));
    }
}
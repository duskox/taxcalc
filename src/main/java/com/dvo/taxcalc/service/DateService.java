package com.dvo.taxcalc.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class DateService {

    public static LocalDate CHRISTMAS_DAY = LocalDate.of(2013, 12, 25);
    public static LocalDate NEW_YEARS_DAY = LocalDate.of(2013, 1, 1);
    public static LocalDate LABOR_DAY = LocalDate.of(2013, 5, 1);

    public boolean isWeekend(LocalDate date) {
        var dayOfWeek = date.getDayOfWeek();
        return dayOfWeek == java.time.DayOfWeek.SATURDAY || dayOfWeek == java.time.DayOfWeek.SUNDAY;
    }

    public boolean isPublicHoliday(LocalDate date) {
        if (date.equals(CHRISTMAS_DAY) ||
                date.equals(NEW_YEARS_DAY) ||
                date.equals(LABOR_DAY)) {
            return true;
        }

        return false;
    }

    public boolean isDayBeforePublicHoliday(LocalDate date) {
        if (date.equals(CHRISTMAS_DAY.minusDays(1)) ||
                date.equals(NEW_YEARS_DAY.minusDays(1)) ||
                date.equals(LABOR_DAY.minusDays(1))) {
            return true;
        }

        return false;
    }

    public boolean isTollFreeDate(LocalDateTime dateTime) {
        var startOfJuly = LocalDateTime.of(2013, 7, 1, 0, 0);
        var endOfJuly = LocalDateTime.of(2013, 7, 31, 23, 59);

        if (startOfJuly.isBefore(dateTime) && endOfJuly.isAfter(dateTime)) {
            return true;
        }

        return false;
    }
}

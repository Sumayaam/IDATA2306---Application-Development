package edu.ntnu.group8.stayfinder.price;

import java.time.LocalDate;

public class HolidayPeriod {
    private LocalDate startDate;
    private LocalDate endDate;

    public HolidayPeriod(LocalDate startDate, LocalDate endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Check if a given date is within the holiday period
    public boolean isHoliday(LocalDate date) {
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }
}
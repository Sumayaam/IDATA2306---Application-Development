package edu.ntnu.group8.stayfinder.price;

import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.Set;
import java.util.HashSet;

public class PriceCalculator {
    private final double normalPrice;
    private final double holidayPrice;
    private final double weekendPrice;
    private final double lowSeasonPrice;
    private final Set<HolidayPeriod> expensivePeriods;
    private final Set<HolidayPeriod> cheapPeriods;

    public PriceCalculator(double normalPrice, double holidayPrice, double weekendPrice, double lowSeasonPrice) {
        this.normalPrice = normalPrice;
        this.holidayPrice = holidayPrice;
        this.weekendPrice = weekendPrice;
        this.lowSeasonPrice = lowSeasonPrice;
        this.expensivePeriods = new HashSet<>();
        this.cheapPeriods = new HashSet<>();

        // Expensive: Summer Holiday (Last week of June + July)
        expensivePeriods.add(new HolidayPeriod(LocalDate.of(2025, 6, 24), LocalDate.of(2025, 7, 31)));
        // Expensive: Christmas & New Year (Dec 20 - Jan 5)
        expensivePeriods.add(new HolidayPeriod(LocalDate.of(2025, 12, 20), LocalDate.of(2026, 1, 5)));

        // Cheap: Low Season (February + March)
        cheapPeriods.add(new HolidayPeriod(LocalDate.of(2025, 2, 1), LocalDate.of(2025, 3, 31)));
        // Cheap: September & October
        cheapPeriods.add(new HolidayPeriod(LocalDate.of(2025, 9, 1), LocalDate.of(2025, 10, 31)));
    }

    public double calculateTotalPrice(LocalDate startDate, LocalDate endDate) {
        double totalCost = 0;

        for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
            totalCost += getDailyRate(date);
        }

        return totalCost;
    }

    private double getDailyRate(LocalDate date) {
        if (isExpensivePeriod(date)) {
            return holidayPrice;
        }
        if (isCheapPeriod(date)) {
            return lowSeasonPrice;
        }
        if (isWeekend(date)) {
            return weekendPrice;
        }
        return normalPrice;
    }

    private boolean isExpensivePeriod(LocalDate date) {
        for (HolidayPeriod period : expensivePeriods) {
            if (period.isHoliday(date)) {
                return true;
            }
        }
        return false;
    }

    private boolean isCheapPeriod(LocalDate date) {
        for (HolidayPeriod period : cheapPeriods) {
            if (period.isHoliday(date)) {
                return true;
            }
        }
        return false;
    }

    private boolean isWeekend(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        return day == DayOfWeek.FRIDAY || day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    // Example method to use the class and avoid the "never used" warning
    public static void main(String[] args) {
        PriceCalculator calculator = new PriceCalculator(100, 150, 120, 80);
        LocalDate start = LocalDate.of(2025, 6, 25);
        LocalDate end = LocalDate.of(2025, 6, 30);
        System.out.println("Total price: " + calculator.calculateTotalPrice(start, end));
    }
}

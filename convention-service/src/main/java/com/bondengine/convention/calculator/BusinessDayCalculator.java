
package com.bondengine.convention.calculator;

import com.bondengine.convention.enums.BusinessDayConvention;
import com.bondengine.convention.repository.HolidayRepository;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;

@Component
public class BusinessDayCalculator {

    private final HolidayRepository holidayRepository;

    public BusinessDayCalculator(HolidayRepository holidayRepository) {
        this.holidayRepository = holidayRepository;
    }

    public boolean isBusinessDay(LocalDate date, String calendarCode) {

        DayOfWeek day = date.getDayOfWeek();

        boolean isWeekend =
                day == DayOfWeek.SATURDAY ||
                day == DayOfWeek.SUNDAY;

        boolean isHoliday =
                holidayRepository.existsByHolidayDateAndCalendarCode(
                        date, calendarCode
                );

        return !isWeekend && !isHoliday;
    }

    public LocalDate adjustDate(
            LocalDate date,
            BusinessDayConvention convention,
            String calendarCode
    ) {

        if (isBusinessDay(date, calendarCode)) {
            return date;
        }

        switch (convention) {

            case FOLLOWING:
                return following(date, calendarCode);

            case MODIFIED_FOLLOWING:
                LocalDate followingDate = following(date, calendarCode);

                if (followingDate.getMonth() != date.getMonth()) {
                    return preceding(date, calendarCode);
                }

                return followingDate;

            case PRECEDING:
                return preceding(date, calendarCode);

            case MODIFIED_PRECEDING:
                LocalDate precedingDate = preceding(date, calendarCode);

                if (precedingDate.getMonth() != date.getMonth()) {
                    return following(date, calendarCode);
                }

                return precedingDate;

            default:
                throw new IllegalArgumentException(
                        "Unsupported business day convention"
                );
        }
    }

    private LocalDate following(LocalDate date, String calendarCode) {

        LocalDate adjusted = date;

        while (!isBusinessDay(adjusted, calendarCode)) {
            adjusted = adjusted.plusDays(1);
        }

        return adjusted;
    }

    private LocalDate preceding(LocalDate date, String calendarCode) {

        LocalDate adjusted = date;

        while (!isBusinessDay(adjusted, calendarCode)) {
            adjusted = adjusted.minusDays(1);
        }

        return adjusted;
    }
}

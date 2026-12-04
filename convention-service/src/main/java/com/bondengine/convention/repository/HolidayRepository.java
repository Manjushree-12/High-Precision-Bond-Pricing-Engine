package com.bondengine.convention.repository;

import com.bondengine.convention.entity.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface HolidayRepository extends JpaRepository<Holiday, Long> {

    boolean existsByHolidayDateAndCalendarCode(
            LocalDate holidayDate,
            String calendarCode
    );

    List<Holiday> findByCalendarCodeAndHolidayDateBetween(
        String calendarCode,
        LocalDate startDate,
        LocalDate endDate
);
    
}
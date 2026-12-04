package com.bondengine.convention.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(
    name = "market_holidays",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_holiday_date_calendar",
            columnNames = {"holiday_date", "calendar_code"}
        )
    }
)
public class Holiday {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long holidayId;

    @Column(name = "holiday_date", nullable = false)
    private LocalDate holidayDate;

    @Column(nullable = false)
    private String description;

    @Column(name = "calendar_code", nullable = false)
    private String calendarCode = "INDIA";

    public Long getHolidayId() {
        return holidayId;
    }

    public void setHolidayId(Long holidayId) {
        this.holidayId = holidayId;
    }

    public LocalDate getHolidayDate() {
        return holidayDate;
    }

    public void setHolidayDate(LocalDate holidayDate) {
        this.holidayDate = holidayDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCalendarCode() {
        return calendarCode;
    }

    public void setCalendarCode(String calendarCode) {
        this.calendarCode = calendarCode;
    }
}
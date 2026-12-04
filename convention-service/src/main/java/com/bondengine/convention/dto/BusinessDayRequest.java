package com.bondengine.convention.dto;

import com.bondengine.convention.enums.BusinessDayConvention;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class BusinessDayRequest {

    @NotNull(message = "Date is required")
    private LocalDate date;

    @NotNull(message = "Business day convention is required")
    private BusinessDayConvention convention;

    private String calendarCode = "INDIA";

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public BusinessDayConvention getConvention() {
        return convention;
    }

    public void setConvention(BusinessDayConvention convention) {
        this.convention = convention;
    }

    public String getCalendarCode() {
        return calendarCode;
    }

    public void setCalendarCode(String calendarCode) {
        this.calendarCode = calendarCode;
    }
}
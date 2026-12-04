
package com.bondengine.cashflow.dto;

import java.time.LocalDate;

public class BusinessDayRequest {

    private LocalDate date;
    private String convention;
    private String calendarCode;

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getConvention() {
        return convention;
    }

    public void setConvention(String convention) {
        this.convention = convention;
    }

    public String getCalendarCode() {
        return calendarCode;
    }

    public void setCalendarCode(String calendarCode) {
        this.calendarCode = calendarCode;
    }
}

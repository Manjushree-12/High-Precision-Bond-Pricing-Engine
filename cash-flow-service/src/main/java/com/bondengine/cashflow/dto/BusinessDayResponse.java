
package com.bondengine.cashflow.dto;

import java.time.LocalDate;

public class BusinessDayResponse {

    private LocalDate originalDate;
    private LocalDate adjustedDate;
    private boolean businessDay;

    public LocalDate getOriginalDate() {
        return originalDate;
    }

    public void setOriginalDate(LocalDate originalDate) {
        this.originalDate = originalDate;
    }

    public LocalDate getAdjustedDate() {
        return adjustedDate;
    }

    public void setAdjustedDate(LocalDate adjustedDate) {
        this.adjustedDate = adjustedDate;
    }

    public boolean isBusinessDay() {
        return businessDay;
    }

    public void setBusinessDay(boolean businessDay) {
        this.businessDay = businessDay;
    }
}

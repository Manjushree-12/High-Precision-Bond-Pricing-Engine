
package com.bondengine.pricing.dto;

import java.math.BigDecimal;

public class DayCountResponse {

    private long actualDays;
    private BigDecimal yearFraction;
    private String convention;
    private String calculationDetails;
    public long getActualDays() {
        return actualDays;
    }
    public void setActualDays(long actualDays) {
        this.actualDays = actualDays;
    }
    public BigDecimal getYearFraction() {
        return yearFraction;
    }
    public void setYearFraction(BigDecimal yearFraction) {
        this.yearFraction = yearFraction;
    }
    public String getConvention() {
        return convention;
    }
    public void setConvention(String convention) {
        this.convention = convention;
    }
    public String getCalculationDetails() {
        return calculationDetails;
    }
    public void setCalculationDetails(String calculationDetails) {
        this.calculationDetails = calculationDetails;
    }

    // Generate getters and setters for all fields.
    
}

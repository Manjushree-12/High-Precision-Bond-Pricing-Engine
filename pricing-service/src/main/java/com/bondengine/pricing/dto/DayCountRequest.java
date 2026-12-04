
package com.bondengine.pricing.dto;

import java.time.LocalDate;

public class DayCountRequest {

    private LocalDate startDate;
    private LocalDate endDate;
    private String convention;
    private String couponFrequency;
    private LocalDate referencePeriodStart;
    private LocalDate referencePeriodEnd;
    private LocalDate maturityDate;
    public LocalDate getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    public String getConvention() {
        return convention;
    }
    public void setConvention(String convention) {
        this.convention = convention;
    }
    public String getCouponFrequency() {
        return couponFrequency;
    }
    public void setCouponFrequency(String couponFrequency) {
        this.couponFrequency = couponFrequency;
    }
    public LocalDate getReferencePeriodStart() {
        return referencePeriodStart;
    }
    public void setReferencePeriodStart(LocalDate referencePeriodStart) {
        this.referencePeriodStart = referencePeriodStart;
    }
    public LocalDate getReferencePeriodEnd() {
        return referencePeriodEnd;
    }
    public void setReferencePeriodEnd(LocalDate referencePeriodEnd) {
        this.referencePeriodEnd = referencePeriodEnd;
    }
    public LocalDate getMaturityDate() {
        return maturityDate;
    }
    public void setMaturityDate(LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    // Generate getters and setters for all fields.
    
}

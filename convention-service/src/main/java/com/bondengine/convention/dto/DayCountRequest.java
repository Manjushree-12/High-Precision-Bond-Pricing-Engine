package com.bondengine.convention.dto;

import com.bondengine.convention.enums.DayCountConvention;
import com.bondengine.convention.enums.CouponFrequency;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class DayCountRequest {

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    @NotNull(message = "Day count convention is required")
    private DayCountConvention convention;

    private CouponFrequency couponFrequency;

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

    public DayCountConvention getConvention() {
        return convention;
    }

    public void setConvention(DayCountConvention convention) {
        this.convention = convention;
    }

    public CouponFrequency getCouponFrequency() {
        return couponFrequency;
    }

    public void setCouponFrequency(CouponFrequency couponFrequency) {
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
}
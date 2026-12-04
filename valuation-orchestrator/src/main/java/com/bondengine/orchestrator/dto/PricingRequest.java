
package com.bondengine.orchestrator.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class PricingRequest {

    @NotNull
    @Positive
    private Long bondId;

    @NotNull
    private LocalDate valuationDate;

    @NotNull
    private LocalDate settlementDate;

    private String dayCountConvention = "ACT_ACT_ICMA";

    public Long getBondId() { return bondId; }
    public void setBondId(Long bondId) { this.bondId = bondId; }

    public LocalDate getValuationDate() { return valuationDate; }
    public void setValuationDate(LocalDate valuationDate) {
        this.valuationDate = valuationDate;
    }

    public LocalDate getSettlementDate() { return settlementDate; }
    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }

    public String getDayCountConvention() { return dayCountConvention; }
    public void setDayCountConvention(String dayCountConvention) {
        this.dayCountConvention = dayCountConvention;
    }
}

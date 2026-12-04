
package com.bondengine.orchestrator.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ValuationRequest {

    @NotNull
    @Positive
    private Long bondId;

    @NotNull
    private LocalDate valuationDate;

    @NotNull
    private LocalDate settlementDate;

    private String dayCountConvention = "ACT_ACT_ICMA";

    @NotNull
    @Positive
    private BigDecimal baseDemand;

    @NotNull
    @Positive
    private BigDecimal newPrice;

    private BigDecimal priceElasticity = new BigDecimal("-2.0");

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

    public BigDecimal getBaseDemand() { return baseDemand; }
    public void setBaseDemand(BigDecimal baseDemand) {
        this.baseDemand = baseDemand;
    }

    public BigDecimal getNewPrice() { return newPrice; }
    public void setNewPrice(BigDecimal newPrice) {
        this.newPrice = newPrice;
    }

    public BigDecimal getPriceElasticity() { return priceElasticity; }
    public void setPriceElasticity(BigDecimal priceElasticity) {
        this.priceElasticity = priceElasticity;
    }
}

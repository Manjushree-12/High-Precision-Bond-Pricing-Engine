
package com.bondengine.demand.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class DemandAnalysisRequest {

    @NotNull
    @Positive
    private BigDecimal basePrice;

    @NotNull
    @Positive
    private BigDecimal baseDemand;

    @NotNull
    @Positive
    private BigDecimal newPrice;

    private BigDecimal priceElasticity = new BigDecimal("-2.0");

    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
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

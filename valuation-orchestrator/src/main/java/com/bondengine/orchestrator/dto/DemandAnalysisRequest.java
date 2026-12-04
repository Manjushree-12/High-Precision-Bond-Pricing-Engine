
package com.bondengine.orchestrator.dto;

import java.math.BigDecimal;

public class DemandAnalysisRequest {

    private BigDecimal basePrice;
    private BigDecimal baseDemand;
    private BigDecimal newPrice;
    private BigDecimal priceElasticity;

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

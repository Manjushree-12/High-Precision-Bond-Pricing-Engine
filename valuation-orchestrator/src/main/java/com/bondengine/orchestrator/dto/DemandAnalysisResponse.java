
package com.bondengine.orchestrator.dto;

import java.math.BigDecimal;

public class DemandAnalysisResponse {

    private BigDecimal basePrice;
    private BigDecimal newPrice;
    private BigDecimal baseDemand;
    private BigDecimal estimatedDemand;
    private BigDecimal priceChangePercentage;
    private BigDecimal demandChangePercentage;
    private BigDecimal priceElasticity;

    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public BigDecimal getNewPrice() { return newPrice; }
    public void setNewPrice(BigDecimal newPrice) {
        this.newPrice = newPrice;
    }

    public BigDecimal getBaseDemand() { return baseDemand; }
    public void setBaseDemand(BigDecimal baseDemand) {
        this.baseDemand = baseDemand;
    }

    public BigDecimal getEstimatedDemand() { return estimatedDemand; }
    public void setEstimatedDemand(BigDecimal estimatedDemand) {
        this.estimatedDemand = estimatedDemand;
    }

    public BigDecimal getPriceChangePercentage() {
        return priceChangePercentage;
    }
    public void setPriceChangePercentage(BigDecimal value) {
        this.priceChangePercentage = value;
    }

    public BigDecimal getDemandChangePercentage() {
        return demandChangePercentage;
    }
    public void setDemandChangePercentage(BigDecimal value) {
        this.demandChangePercentage = value;
    }

    public BigDecimal getPriceElasticity() { return priceElasticity; }
    public void setPriceElasticity(BigDecimal priceElasticity) {
        this.priceElasticity = priceElasticity;
    }
}

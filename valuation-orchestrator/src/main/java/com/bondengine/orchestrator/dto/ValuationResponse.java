
package com.bondengine.orchestrator.dto;

import java.time.LocalDateTime;

public class ValuationResponse {

    private Long bondId;
    private String isin;
    private LocalDateTime calculatedAt;

    private PricingResponse pricing;
    private RiskAnalysisResponse risk;
    private DemandAnalysisResponse demand;

    public Long getBondId() { return bondId; }
    public void setBondId(Long bondId) { this.bondId = bondId; }

    public String getIsin() { return isin; }
    public void setIsin(String isin) { this.isin = isin; }

    public LocalDateTime getCalculatedAt() { return calculatedAt; }
    public void setCalculatedAt(LocalDateTime calculatedAt) {
        this.calculatedAt = calculatedAt;
    }

    public PricingResponse getPricing() { return pricing; }
    public void setPricing(PricingResponse pricing) {
        this.pricing = pricing;
    }

    public RiskAnalysisResponse getRisk() { return risk; }
    public void setRisk(RiskAnalysisResponse risk) {
        this.risk = risk;
    }

    public DemandAnalysisResponse getDemand() { return demand; }
    public void setDemand(DemandAnalysisResponse demand) {
        this.demand = demand;
    }
}

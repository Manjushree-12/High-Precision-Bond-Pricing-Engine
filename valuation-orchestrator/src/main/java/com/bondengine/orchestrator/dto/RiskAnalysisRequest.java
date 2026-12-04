
package com.bondengine.orchestrator.dto;

import java.math.BigDecimal;
import java.util.List;

public class RiskAnalysisRequest {

    private Long bondId;
    private String isin;
    private BigDecimal marketYield;
    private String couponFrequency;
    private List<CashFlowValuation> cashFlowValuations;

    public Long getBondId() { return bondId; }
    public void setBondId(Long bondId) { this.bondId = bondId; }

    public String getIsin() { return isin; }
    public void setIsin(String isin) { this.isin = isin; }

    public BigDecimal getMarketYield() { return marketYield; }
    public void setMarketYield(BigDecimal marketYield) {
        this.marketYield = marketYield;
    }

    public String getCouponFrequency() { return couponFrequency; }
    public void setCouponFrequency(String couponFrequency) {
        this.couponFrequency = couponFrequency;
    }

    public List<CashFlowValuation> getCashFlowValuations() {
        return cashFlowValuations;
    }

    public void setCashFlowValuations(
            List<CashFlowValuation> cashFlowValuations) {
        this.cashFlowValuations = cashFlowValuations;
    }
}

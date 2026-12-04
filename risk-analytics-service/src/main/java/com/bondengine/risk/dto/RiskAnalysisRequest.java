
package com.bondengine.risk.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public class RiskAnalysisRequest {

    @NotNull
    @Positive
    private Long bondId;

    private String isin;

    @NotNull
    @Positive
    private BigDecimal marketYield;

    // Null is allowed for zero-coupon bonds.
    private String couponFrequency;

    @NotEmpty
    private List<@Valid CashFlowRiskInput> cashFlowValuations;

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

    public List<CashFlowRiskInput> getCashFlowValuations() {
        return cashFlowValuations;
    }

    public void setCashFlowValuations(
            List<CashFlowRiskInput> cashFlowValuations) {
        this.cashFlowValuations = cashFlowValuations;
    }
}

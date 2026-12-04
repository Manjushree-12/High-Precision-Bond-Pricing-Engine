
package com.bondengine.pricing.dto;

import java.math.BigDecimal;
import java.util.List;

public class PricingResponse {

    private Long bondId;
    private String isin;

    private BigDecimal marketYield;
    private BigDecimal cleanPrice;
    private BigDecimal dirtyPrice;
    private BigDecimal accruedInterest;

    private List<CashFlowValuation> cashFlowValuations;
    private String couponFrequency;
    

public String getCouponFrequency() {
    return couponFrequency;
}

public void setCouponFrequency(String couponFrequency) {
    this.couponFrequency = couponFrequency;
}

    public Long getBondId() {
        return bondId;
    }

    public void setBondId(Long bondId) {
        this.bondId = bondId;
    }

    public String getIsin() {
        return isin;
    }

    public void setIsin(String isin) {
        this.isin = isin;
    }

    public BigDecimal getMarketYield() {
        return marketYield;
    }

    public void setMarketYield(BigDecimal marketYield) {
        this.marketYield = marketYield;
    }

    public BigDecimal getCleanPrice() {
        return cleanPrice;
    }

    public void setCleanPrice(BigDecimal cleanPrice) {
        this.cleanPrice = cleanPrice;
    }

    public BigDecimal getDirtyPrice() {
        return dirtyPrice;
    }

    public void setDirtyPrice(BigDecimal dirtyPrice) {
        this.dirtyPrice = dirtyPrice;
    }

    public BigDecimal getAccruedInterest() {
        return accruedInterest;
    }

    public void setAccruedInterest(BigDecimal accruedInterest) {
        this.accruedInterest = accruedInterest;
    }

    public List<CashFlowValuation> getCashFlowValuations() {
        return cashFlowValuations;
    }

    public void setCashFlowValuations(List<CashFlowValuation> cashFlowValuations) {
        this.cashFlowValuations = cashFlowValuations;
    }
}

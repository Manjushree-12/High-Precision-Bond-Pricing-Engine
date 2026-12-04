package com.bondengine.pricing.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MarketQuoteResponse {

    private Long quoteId;
    private String isin;
    private String quoteType;
    private BigDecimal quoteValue;
    private String currency;
    private LocalDateTime observedAt;
    private Long snapshotId;
    public Long getQuoteId() {
        return quoteId;
    }
    public void setQuoteId(Long quoteId) {
        this.quoteId = quoteId;
    }
    public String getIsin() {
        return isin;
    }
    public void setIsin(String isin) {
        this.isin = isin;
    }
    public String getQuoteType() {
        return quoteType;
    }
    public void setQuoteType(String quoteType) {
        this.quoteType = quoteType;
    }
    public BigDecimal getQuoteValue() {
        return quoteValue;
    }
    public void setQuoteValue(BigDecimal quoteValue) {
        this.quoteValue = quoteValue;
    }
    public String getCurrency() {
        return currency;
    }
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    public LocalDateTime getObservedAt() {
        return observedAt;
    }
    public void setObservedAt(LocalDateTime observedAt) {
        this.observedAt = observedAt;
    }
    public Long getSnapshotId() {
        return snapshotId;
    }
    public void setSnapshotId(Long snapshotId) {
        this.snapshotId = snapshotId;
    }

    // Generate getters and setters for all fields
    
}
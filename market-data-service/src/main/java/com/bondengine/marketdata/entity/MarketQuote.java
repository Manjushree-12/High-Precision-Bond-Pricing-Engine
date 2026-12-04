package com.bondengine.marketdata.entity;

import com.bondengine.marketdata.enums.QuoteType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(
    name = "market_quotes",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_snapshot_isin_quote_type_time",
            columnNames = {
                "snapshot_id",
                "isin",
                "quote_type",
                "observed_at"
            }
        )
    }
)
public class MarketQuote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long quoteId;

    @Column(nullable = false, length = 12)
    private String isin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuoteType quoteType;

    @Column(nullable = false, precision = 18, scale = 6)
    private BigDecimal quoteValue;

    @Column(nullable = false, length = 3)
    private String currency = "INR";

    @Column(nullable = false)
    private LocalDateTime observedAt;

    @ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "snapshot_id", nullable = false)
private MarketSnapshot snapshot;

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

    public QuoteType getQuoteType() {
        return quoteType;
    }

    public void setQuoteType(QuoteType quoteType) {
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

    public MarketSnapshot getSnapshot() {
        return snapshot;
    }

    public void setSnapshot(MarketSnapshot snapshot) {
        this.snapshot = snapshot;
    }

}

package com.bondengine.marketdata.dto;

import com.bondengine.marketdata.enums.QuoteType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MarketQuoteRequest {

    @NotBlank(message = "ISIN is required")
@Pattern(
    regexp = "^IN[A-Z0-9]{9}[0-9]$",
    message = "Invalid Indian ISIN format"
)
private String isin;

    @NotNull(message = "Quote type is required")
    private QuoteType quoteType;

    @NotNull(message = "Quote value is required")
    @Positive(message = "Quote value must be greater than zero")
    private BigDecimal quoteValue;

    @NotBlank(message = "Currency is required")
@Pattern(
    regexp = "^INR$",
    message = "Only INR currency is currently supported"
)
private String currency = "INR";

    @NotNull(message = "Observation time is required")
    private LocalDateTime observedAt;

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
    @AssertTrue(message = "Yield quotes must be between 0 and 100")
public boolean isValidQuoteValueForType() {

    if (quoteType == null || quoteValue == null) {
        return true;
    }

    if (quoteType == QuoteType.YIELD ||
        quoteType == QuoteType.BENCHMARK_YIELD) {

        return quoteValue.compareTo(BigDecimal.ZERO) > 0 &&
               quoteValue.compareTo(new BigDecimal("100")) <= 0;
    }

    return quoteValue.compareTo(BigDecimal.ZERO) > 0;
}

    
    // Generate getters and setters
}
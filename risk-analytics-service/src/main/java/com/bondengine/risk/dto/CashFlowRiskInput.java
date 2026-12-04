
package com.bondengine.risk.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CashFlowRiskInput {

    @NotNull
    private LocalDate paymentDate;

    @NotNull
    @Positive
    private BigDecimal cashFlowAmount;

    @NotNull
    @Positive
    private BigDecimal yearFraction;

    @NotNull
    @Positive
    private BigDecimal discountFactor;

    @NotNull
    @Positive
    private BigDecimal presentValue;

    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public BigDecimal getCashFlowAmount() { return cashFlowAmount; }
    public void setCashFlowAmount(BigDecimal cashFlowAmount) {
        this.cashFlowAmount = cashFlowAmount;
    }

    public BigDecimal getYearFraction() { return yearFraction; }
    public void setYearFraction(BigDecimal yearFraction) {
        this.yearFraction = yearFraction;
    }

    public BigDecimal getDiscountFactor() { return discountFactor; }
    public void setDiscountFactor(BigDecimal discountFactor) {
        this.discountFactor = discountFactor;
    }

    public BigDecimal getPresentValue() { return presentValue; }
    public void setPresentValue(BigDecimal presentValue) {
        this.presentValue = presentValue;
    }
}

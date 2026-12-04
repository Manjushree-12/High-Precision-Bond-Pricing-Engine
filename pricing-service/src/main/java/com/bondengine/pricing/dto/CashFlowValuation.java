
package com.bondengine.pricing.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CashFlowValuation {

    private LocalDate paymentDate;
    private BigDecimal cashFlowAmount;
    private BigDecimal yearFraction;
    private BigDecimal discountFactor;
    private BigDecimal presentValue;

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public BigDecimal getCashFlowAmount() {
        return cashFlowAmount;
    }

    public void setCashFlowAmount(BigDecimal cashFlowAmount) {
        this.cashFlowAmount = cashFlowAmount;
    }

    public BigDecimal getYearFraction() {
        return yearFraction;
    }

    public void setYearFraction(BigDecimal yearFraction) {
        this.yearFraction = yearFraction;
    }

    public BigDecimal getDiscountFactor() {
        return discountFactor;
    }

    public void setDiscountFactor(BigDecimal discountFactor) {
        this.discountFactor = discountFactor;
    }

    public BigDecimal getPresentValue() {
        return presentValue;
    }

    public void setPresentValue(BigDecimal presentValue) {
        this.presentValue = presentValue;
    }
}

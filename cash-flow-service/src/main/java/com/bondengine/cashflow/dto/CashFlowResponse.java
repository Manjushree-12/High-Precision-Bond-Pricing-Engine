
package com.bondengine.cashflow.dto;

import com.bondengine.cashflow.enums.CashFlowType;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CashFlowResponse {

    private Long cashFlowId;
    private Long bondId;
    private String isin;
    private LocalDate paymentDate;
    private BigDecimal couponAmount;
    private BigDecimal principalAmount;
    private BigDecimal totalAmount;
    private CashFlowType cashFlowType;
    private LocalDate contractualDate;

    public Long getCashFlowId() {
        return cashFlowId;
    }

    public void setCashFlowId(Long cashFlowId) {
        this.cashFlowId = cashFlowId;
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

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public BigDecimal getCouponAmount() {
        return couponAmount;
    }

    public void setCouponAmount(BigDecimal couponAmount) {
        this.couponAmount = couponAmount;
    }

    public BigDecimal getPrincipalAmount() {
        return principalAmount;
    }

    public void setPrincipalAmount(BigDecimal principalAmount) {
        this.principalAmount = principalAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public CashFlowType getCashFlowType() {
        return cashFlowType;
    }

    public void setCashFlowType(CashFlowType cashFlowType) {
        this.cashFlowType = cashFlowType;
    }

    public LocalDate getContractualDate() {
        return contractualDate;
    }

    public void setContractualDate(LocalDate contractualDate) {
        this.contractualDate = contractualDate;
    }
    
}

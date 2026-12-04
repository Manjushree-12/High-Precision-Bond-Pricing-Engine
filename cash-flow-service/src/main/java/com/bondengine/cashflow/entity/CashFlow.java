
package com.bondengine.cashflow.entity;

import com.bondengine.cashflow.enums.CashFlowType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "cash_flows")
public class CashFlow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cashFlowId;

    @Column(nullable = false)
    private Long bondId;

    @Column(nullable = false)
    private String isin;

    @Column(nullable = false)
    private LocalDate paymentDate;

    @Column(nullable = false, precision = 18, scale = 6)
    private BigDecimal couponAmount;

    @Column(nullable = false, precision = 18, scale = 6)
    private BigDecimal principalAmount;

    @Column(nullable = false, precision = 18, scale = 6)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CashFlowType cashFlowType;

    @Column(nullable = false)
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

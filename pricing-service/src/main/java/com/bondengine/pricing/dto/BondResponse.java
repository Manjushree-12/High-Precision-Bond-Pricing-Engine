package com.bondengine.pricing.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BondResponse {

    private Long bondId;
    private String isin;
    private String issuerName;
    private BigDecimal faceValue;
    private BigDecimal couponRate;
    private String couponFrequency;
    private LocalDate issueDate;
    private LocalDate maturityDate;
    private String currency;
    private String bondType;
    private String status;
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
    public String getIssuerName() {
        return issuerName;
    }
    public void setIssuerName(String issuerName) {
        this.issuerName = issuerName;
    }
    public BigDecimal getFaceValue() {
        return faceValue;
    }
    public void setFaceValue(BigDecimal faceValue) {
        this.faceValue = faceValue;
    }
    public BigDecimal getCouponRate() {
        return couponRate;
    }
    public void setCouponRate(BigDecimal couponRate) {
        this.couponRate = couponRate;
    }
    public String getCouponFrequency() {
        return couponFrequency;
    }
    public void setCouponFrequency(String couponFrequency) {
        this.couponFrequency = couponFrequency;
    }
    public LocalDate getIssueDate() {
        return issueDate;
    }
    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }
    public LocalDate getMaturityDate() {
        return maturityDate;
    }
    public void setMaturityDate(LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }
    public String getCurrency() {
        return currency;
    }
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    public String getBondType() {
        return bondType;
    }
    public void setBondType(String bondType) {
        this.bondType = bondType;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    // Generate getters and setters for all fields
}
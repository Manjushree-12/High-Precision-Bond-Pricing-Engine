package com.bondengine.bondmaster.dto;

import com.bondengine.bondmaster.enums.BondType;
import com.bondengine.bondmaster.enums.CouponFrequency;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.bondengine.bondmaster.enums.CouponFrequency;


public class BondResponse {

    private Long bondId;
    private String isin;
    private String issuerName;
    private BigDecimal faceValue;
    private BigDecimal couponRate;
    private CouponFrequency couponFrequency;
    private LocalDate issueDate;
    private LocalDate maturityDate;
    private String currency;
    private BondType bondType;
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
    public BondType getBondType() {
        return bondType;
    }
    public void setBondType(BondType bondType) {
        this.bondType = bondType;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public BigDecimal getCouponRate() {
        return couponRate;
    }
    public void setCouponRate(BigDecimal couponRate) {
        this.couponRate = couponRate;
    }
    public CouponFrequency getCouponFrequency() {
        return couponFrequency;
    }
    public void setCouponFrequency(CouponFrequency couponFrequency) {
        this.couponFrequency = couponFrequency;
    }

    // Getters and setters

}
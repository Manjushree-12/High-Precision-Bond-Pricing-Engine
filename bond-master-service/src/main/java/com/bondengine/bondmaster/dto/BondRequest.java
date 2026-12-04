package com.bondengine.bondmaster.dto;

import com.bondengine.bondmaster.enums.BondType;
import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.*;
import com.bondengine.bondmaster.enums.CouponFrequency;

public class BondRequest {

    @NotBlank(message = "ISIN is required")
    @Size(min = 12, max = 12, message = "ISIN must contain 12 characters")
    private String isin;

    @NotBlank(message = "Issuer name is required")
    private String issuerName;

    @NotNull(message = "Face value is required")
    @Positive(message = "Face value must be greater than zero")
    private BigDecimal faceValue;

    @NotNull(message = "Coupon rate is required")
    @PositiveOrZero(message = "Coupon rate cannot be negative")
    @DecimalMax(value = "100.0000", message = "Coupon rate cannot exceed 100%")
    private BigDecimal couponRate;

    private CouponFrequency couponFrequency;

    @NotNull(message = "Issue date is required")
    private LocalDate issueDate;

    @NotNull(message = "Maturity date is required")
    private LocalDate maturityDate;

    @NotBlank(message = "Currency is required")
    private String currency;

    @NotNull(message = "Bond type is required")
    private BondType bondType;

    private String status;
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
package com.bondengine.bondmaster.entity;

import com.bondengine.bondmaster.enums.BondType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import com.bondengine.bondmaster.enums.CouponFrequency;

@Entity
@Table(name = "bonds")
public class Bond {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bondId;

    @Column(unique = true, length = 20)
    private String isin;

    @Column(nullable = false, length = 200)
    private String issuerName;

    @Column(nullable = false, precision = 18, scale = 6)
    private BigDecimal faceValue;

    @Column(nullable = false, precision = 8, scale = 4)
    private BigDecimal couponRate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private CouponFrequency couponFrequency;

    @Column(nullable = false)
    private LocalDate issueDate;

    @Column(nullable = false)
    private LocalDate maturityDate;

    @Column(nullable = false, length = 3)
    private String currency = "INR";

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BondType bondType;

    @Column(nullable = false)
    private String status = "ACTIVE";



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
    public Bond() {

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






}
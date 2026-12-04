package com.bondengine.orchestrator.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "valuation_results")
public class ValuationResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long valuationId;

    @Column(nullable = false)
    private Long bondId;

    @Column(nullable = false, length = 12)
    private String isin;

    @Column(nullable = false)
    private LocalDate valuationDate;

    @Column(nullable = false)
    private LocalDate settlementDate;

    @Column(nullable = false)
    private LocalDateTime calculatedAt;

    @Column(precision = 12, scale = 6)
    private BigDecimal marketYield;

    @Column(precision = 18, scale = 6)
    private BigDecimal cleanPrice;

    @Column(precision = 18, scale = 6)
    private BigDecimal dirtyPrice;

    @Column(precision = 18, scale = 6)
    private BigDecimal accruedInterest;

    @Column(precision = 18, scale = 12)
    private BigDecimal macaulayDuration;

    @Column(precision = 18, scale = 12)
    private BigDecimal modifiedDuration;

    @Column(precision = 18, scale = 12)
    private BigDecimal convexity;

    @Column(precision = 18, scale = 6)
    private BigDecimal dv01;

    @Column(precision = 18, scale = 6)
    private BigDecimal baseDemand;

    @Column(precision = 18, scale = 6)
    private BigDecimal newPrice;

    @Column(precision = 18, scale = 6)
    private BigDecimal estimatedDemand;

    @Column(precision = 12, scale = 6)
    private BigDecimal priceElasticity;

    @Column(precision = 12, scale = 6)
    private BigDecimal demandChangePercentage;

    @Column(nullable = false)
    private String dayCountConvention;

    private String couponFrequency;

    // Getters and setters

    public Long getValuationId() {
        return valuationId;
    }

    public void setValuationId(Long valuationId) {
        this.valuationId = valuationId;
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

    public LocalDate getValuationDate() {
        return valuationDate;
    }

    public void setValuationDate(LocalDate valuationDate) {
        this.valuationDate = valuationDate;
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }

    public LocalDateTime getCalculatedAt() {
        return calculatedAt;
    }

    public void setCalculatedAt(LocalDateTime calculatedAt) {
        this.calculatedAt = calculatedAt;
    }

    public BigDecimal getMarketYield() {
        return marketYield;
    }

    public void setMarketYield(BigDecimal marketYield) {
        this.marketYield = marketYield;
    }

    public BigDecimal getCleanPrice() {
        return cleanPrice;
    }

    public void setCleanPrice(BigDecimal cleanPrice) {
        this.cleanPrice = cleanPrice;
    }

    public BigDecimal getDirtyPrice() {
        return dirtyPrice;
    }

    public void setDirtyPrice(BigDecimal dirtyPrice) {
        this.dirtyPrice = dirtyPrice;
    }

    public BigDecimal getAccruedInterest() {
        return accruedInterest;
    }

    public void setAccruedInterest(BigDecimal accruedInterest) {
        this.accruedInterest = accruedInterest;
    }

    public BigDecimal getMacaulayDuration() {
        return macaulayDuration;
    }

    public void setMacaulayDuration(BigDecimal macaulayDuration) {
        this.macaulayDuration = macaulayDuration;
    }

    public BigDecimal getModifiedDuration() {
        return modifiedDuration;
    }

    public void setModifiedDuration(BigDecimal modifiedDuration) {
        this.modifiedDuration = modifiedDuration;
    }

    public BigDecimal getConvexity() {
        return convexity;
    }

    public void setConvexity(BigDecimal convexity) {
        this.convexity = convexity;
    }

    public BigDecimal getDv01() {
        return dv01;
    }

    public void setDv01(BigDecimal dv01) {
        this.dv01 = dv01;
    }

    public BigDecimal getBaseDemand() {
        return baseDemand;
    }

    public void setBaseDemand(BigDecimal baseDemand) {
        this.baseDemand = baseDemand;
    }

    public BigDecimal getNewPrice() {
        return newPrice;
    }

    public void setNewPrice(BigDecimal newPrice) {
        this.newPrice = newPrice;
    }

    public BigDecimal getEstimatedDemand() {
        return estimatedDemand;
    }

    public void setEstimatedDemand(BigDecimal estimatedDemand) {
        this.estimatedDemand = estimatedDemand;
    }

    public BigDecimal getPriceElasticity() {
        return priceElasticity;
    }

    public void setPriceElasticity(BigDecimal priceElasticity) {
        this.priceElasticity = priceElasticity;
    }

    public BigDecimal getDemandChangePercentage() {
        return demandChangePercentage;
    }

    public void setDemandChangePercentage(BigDecimal demandChangePercentage) {
        this.demandChangePercentage = demandChangePercentage;
    }

    public String getDayCountConvention() {
        return dayCountConvention;
    }

    public void setDayCountConvention(String dayCountConvention) {
        this.dayCountConvention = dayCountConvention;
    }

    public String getCouponFrequency() {
        return couponFrequency;
    }

    public void setCouponFrequency(String couponFrequency) {
        this.couponFrequency = couponFrequency;
    }
}
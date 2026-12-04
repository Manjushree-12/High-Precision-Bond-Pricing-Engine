package com.bondengine.marketdata.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class MarketSnapshotResponse {

    private Long snapshotId;
    private LocalDate snapshotDate;
    private String source;
    private String status;
    private LocalDateTime createdAt;
    public Long getSnapshotId() {
        return snapshotId;
    }
    public void setSnapshotId(Long snapshotId) {
        this.snapshotId = snapshotId;
    }
    public LocalDate getSnapshotDate() {
        return snapshotDate;
    }
    public void setSnapshotDate(LocalDate snapshotDate) {
        this.snapshotDate = snapshotDate;
    }
    public String getSource() {
        return source;
    }
    public void setSource(String source) {
        this.source = source;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // Generate getters and setters
}
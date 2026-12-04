package com.bondengine.marketdata.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class MarketSnapshotRequest {

    @NotNull(message = "Snapshot date is required")
    private LocalDate snapshotDate;

    @NotBlank(message = "Source is required")
    private String source;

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

    // Generate getters and setters
    
}

package com.bondengine.marketdata.controller;

import com.bondengine.marketdata.dto.*;
import com.bondengine.marketdata.enums.QuoteType;
import com.bondengine.marketdata.service.MarketDataService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/market-data")
public class MarketDataController {

    private final MarketDataService marketDataService;

    public MarketDataController(MarketDataService marketDataService) {
        this.marketDataService = marketDataService;
    }

    @PostMapping("/snapshots")
    public MarketSnapshotResponse createSnapshot(
            @Valid @RequestBody MarketSnapshotRequest request) {
        return marketDataService.createSnapshot(request);
    }

    @GetMapping("/snapshots")
    public List<MarketSnapshotResponse> getAllSnapshots() {
        return marketDataService.getAllSnapshots();
    }

    @PostMapping("/snapshots/{snapshotId}/quotes")
    public MarketQuoteResponse addQuote(
            @PathVariable Long snapshotId,
            @Valid @RequestBody MarketQuoteRequest request) {
        return marketDataService.addQuote(snapshotId, request);
    }

    @GetMapping("/snapshots/{snapshotId}/quotes")
    public List<MarketQuoteResponse> getQuotesBySnapshot(
            @PathVariable Long snapshotId) {
        return marketDataService.getQuotesBySnapshot(snapshotId);
    }

    @GetMapping("/quotes/isin/{isin}")
    public List<MarketQuoteResponse> getQuotesByIsin(
            @PathVariable String isin) {
        return marketDataService.getQuotesByIsin(isin);
    }

    @PutMapping("/snapshots/{snapshotId}/complete")
    public MarketSnapshotResponse completeSnapshot(
            @PathVariable Long snapshotId) {
        return marketDataService.completeSnapshot(snapshotId);
    }
    @GetMapping("/quotes/historical")
public MarketQuoteResponse getHistoricalQuote(
        @RequestParam String isin,
        @RequestParam QuoteType quoteType,
        @RequestParam LocalDate valuationDate) {

    return marketDataService.getHistoricalQuote(
            isin,
            quoteType,
            valuationDate
    );
}
}

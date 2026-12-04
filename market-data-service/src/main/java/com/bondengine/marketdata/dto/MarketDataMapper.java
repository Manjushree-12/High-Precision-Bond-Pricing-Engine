package com.bondengine.marketdata.dto;

import com.bondengine.marketdata.entity.MarketSnapshot;
import com.bondengine.marketdata.entity.MarketQuote;

public class MarketDataMapper {

    // Entity to Snapshot Response
    public static MarketSnapshotResponse toSnapshotResponse(
            MarketSnapshot snapshot) {

        MarketSnapshotResponse response = new MarketSnapshotResponse();

        response.setSnapshotId(snapshot.getSnapshotId());
        response.setSnapshotDate(snapshot.getSnapshotDate());
        response.setSource(snapshot.getSource());
        response.setStatus(snapshot.getStatus());
        response.setCreatedAt(snapshot.getCreatedAt());

        return response;
    }

    // Entity to Quote Response
    public static MarketQuoteResponse toQuoteResponse(
            MarketQuote quote) {

        MarketQuoteResponse response = new MarketQuoteResponse();

        response.setQuoteId(quote.getQuoteId());
        response.setIsin(quote.getIsin());
        response.setQuoteType(quote.getQuoteType());
        response.setQuoteValue(quote.getQuoteValue());
        response.setCurrency(quote.getCurrency());
        response.setObservedAt(quote.getObservedAt());
        response.setSnapshotId(quote.getSnapshot().getSnapshotId());

        return response;
    }
}
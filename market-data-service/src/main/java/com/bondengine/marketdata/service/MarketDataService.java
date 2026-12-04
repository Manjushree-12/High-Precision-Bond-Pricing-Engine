
package com.bondengine.marketdata.service;

import com.bondengine.marketdata.dto.*;
import com.bondengine.marketdata.entity.*;
import com.bondengine.marketdata.enums.QuoteType;
import com.bondengine.marketdata.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
@Service
public class MarketDataService {

    private final MarketSnapshotRepository snapshotRepository;
    private final MarketQuoteRepository quoteRepository;

    public MarketDataService(
            MarketSnapshotRepository snapshotRepository,
            MarketQuoteRepository quoteRepository) {

        this.snapshotRepository = snapshotRepository;
        this.quoteRepository = quoteRepository;
    }

    // 1. Create market snapshot
    public MarketSnapshotResponse createSnapshot(
            MarketSnapshotRequest request) {

        MarketSnapshot snapshot = new MarketSnapshot();

        snapshot.setSnapshotDate(request.getSnapshotDate());
        snapshot.setSource(request.getSource());

        MarketSnapshot savedSnapshot =
                snapshotRepository.save(snapshot);

        return MarketDataMapper.toSnapshotResponse(savedSnapshot);
    }

    // 2. Add quote to snapshot
    @Transactional
    public MarketQuoteResponse addQuote(
            Long snapshotId,
            MarketQuoteRequest request) {

        MarketSnapshot snapshot = snapshotRepository.findByIdWithLock(snapshotId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Market snapshot not found"
                ));
         boolean quoteExists =
        quoteRepository.existsBySnapshotSnapshotIdAndIsinAndQuoteTypeAndObservedAt(
                snapshotId,
                request.getIsin(),
                request.getQuoteType(),
                request.getObservedAt()
        );

if (quoteExists) {
    throw new ResponseStatusException(
            HttpStatus.CONFLICT,
            "A quote already exists for this ISIN, quote type and observation time in this snapshot"
    );
}                if (!request.getObservedAt().toLocalDate()
        .equals(snapshot.getSnapshotDate())) {

    throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Quote observation date must match snapshot date"
    );
}

        if (snapshot.getStatus().equals("COMPLETE")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot add quotes to a completed snapshot"
            );
        }

        MarketQuote quote = new MarketQuote();

        quote.setIsin(request.getIsin());
        quote.setQuoteType(request.getQuoteType());
        quote.setQuoteValue(request.getQuoteValue());
        quote.setCurrency(request.getCurrency());
        quote.setObservedAt(request.getObservedAt());
        quote.setSnapshot(snapshot);

        MarketQuote savedQuote = quoteRepository.save(quote);

        return MarketDataMapper.toQuoteResponse(savedQuote);
    }

    // 3. Get all snapshots
    public List<MarketSnapshotResponse> getAllSnapshots() {

        return snapshotRepository.findAll()
                .stream()
                .map(MarketDataMapper::toSnapshotResponse)
                .toList();
    }

    // 4. Get quotes by snapshot ID
    public List<MarketQuoteResponse> getQuotesBySnapshot(
            Long snapshotId) {

        if (!snapshotRepository.existsById(snapshotId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Market snapshot not found"
            );
        }

        return quoteRepository.findBySnapshotSnapshotId(snapshotId)
                .stream()
                .map(MarketDataMapper::toQuoteResponse)
                .toList();
    }

    // 5. Get historical quotes by ISIN
    public List<MarketQuoteResponse> getQuotesByIsin(String isin) {

        return quoteRepository.findByIsin(isin)
                .stream()
                .map(MarketDataMapper::toQuoteResponse)
                .toList();
    }

    // 6. Complete market snapshot
    @Transactional
    public MarketSnapshotResponse completeSnapshot(Long snapshotId) {

        MarketSnapshot snapshot = snapshotRepository.findByIdWithLock(snapshotId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Market snapshot not found"
                ));

        if (snapshot.getStatus().equals("COMPLETE")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Snapshot is already complete"
            );
        }

        List<MarketQuote> quotes =
                quoteRepository.findBySnapshotSnapshotId(snapshotId);

        if (quotes.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot complete an empty market snapshot"
            );
        }

        snapshot.setStatus("COMPLETE");

        MarketSnapshot savedSnapshot =
                snapshotRepository.save(snapshot);

        return MarketDataMapper.toSnapshotResponse(savedSnapshot);
    }
   public MarketQuoteResponse getHistoricalQuote(
        String isin,
        QuoteType quoteType,
        LocalDate valuationDate) {

    MarketQuote quote = quoteRepository.findHistoricalQuote(
            isin,
            quoteType,
            valuationDate,
            org.springframework.data.domain.PageRequest.of(0, 1)
    ).stream()
     .findFirst()
     .orElseThrow(() -> new ResponseStatusException(
             HttpStatus.NOT_FOUND,
             "No matching historical quote found for the valuation date"
     ));

    return MarketDataMapper.toQuoteResponse(quote);
}
}

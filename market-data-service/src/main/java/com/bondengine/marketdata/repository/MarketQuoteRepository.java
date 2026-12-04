
package com.bondengine.marketdata.repository;

import com.bondengine.marketdata.entity.MarketQuote;
import com.bondengine.marketdata.enums.QuoteType;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface MarketQuoteRepository extends JpaRepository<MarketQuote, Long> {

    List<MarketQuote> findBySnapshotSnapshotId(Long snapshotId);

    List<MarketQuote> findByIsin(String isin);

    Optional<MarketQuote> findFirstBySnapshotSnapshotIdAndIsinAndQuoteType(
            Long snapshotId,
            String isin,
            QuoteType quoteType
    );

    @Query("""
        SELECT q FROM MarketQuote q
        JOIN q.snapshot s
        WHERE s.status = 'COMPLETE'
        AND s.snapshotDate <= :valuationDate
        AND q.isin = :isin
        AND q.quoteType = :quoteType
        ORDER BY s.snapshotDate DESC, s.createdAt DESC
        """)
    Page<MarketQuote> findHistoricalQuote(
            @Param("isin") String isin,
            @Param("quoteType") QuoteType quoteType,
            @Param("valuationDate") LocalDate valuationDate,
            Pageable pageable
    );
    boolean existsBySnapshotSnapshotIdAndIsinAndQuoteTypeAndObservedAt(
        Long snapshotId,
        String isin,
        QuoteType quoteType,
        LocalDateTime observedAt
);
}

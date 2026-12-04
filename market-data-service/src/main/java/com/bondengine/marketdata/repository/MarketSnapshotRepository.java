
package com.bondengine.marketdata.repository;

import com.bondengine.marketdata.entity.MarketSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
public interface MarketSnapshotRepository
        extends JpaRepository<MarketSnapshot, Long> {

    Optional<MarketSnapshot>
    findFirstByStatusAndSnapshotDateLessThanEqualOrderBySnapshotDateDescCreatedAtDesc(
            String status,
            LocalDate valuationDate
    );
    @Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("SELECT s FROM MarketSnapshot s WHERE s.snapshotId = :snapshotId")
Optional<MarketSnapshot> findByIdWithLock(
        @Param("snapshotId") Long snapshotId
);
}

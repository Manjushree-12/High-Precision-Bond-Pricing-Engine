package com.bondengine.orchestrator.repository;

import com.bondengine.orchestrator.entity.ValuationResult;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ValuationResultRepository
        extends JpaRepository<ValuationResult, Long> {

    List<ValuationResult> findByBondIdOrderByCalculatedAtDesc(Long bondId);
}
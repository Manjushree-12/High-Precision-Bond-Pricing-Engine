package com.bondengine.orchestrator.controller;

import com.bondengine.orchestrator.entity.ValuationResult;
import com.bondengine.orchestrator.repository.ValuationResultRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/valuations")
public class ValuationHistoryController {

    private final ValuationResultRepository repository;

    public ValuationHistoryController(
            ValuationResultRepository repository) {
        this.repository = repository;
    }

    // Get all valuation records
    @GetMapping("/history")
    public List<ValuationResult> getAllValuations() {
        return repository.findAll();
    }

    // Get a valuation by its ID
    @GetMapping("/history/{valuationId}")
    public ValuationResult getValuationById(
            @PathVariable Long valuationId) {

        return repository.findById(valuationId)
                .orElseThrow(() ->
                        new RuntimeException("Valuation not found"));
    }

    // Get valuation history for a particular bond
    @GetMapping("/history/bond/{bondId}")
    public List<ValuationResult> getBondHistory(
            @PathVariable Long bondId) {

        return repository.findByBondIdOrderByCalculatedAtDesc(bondId);
    }
}
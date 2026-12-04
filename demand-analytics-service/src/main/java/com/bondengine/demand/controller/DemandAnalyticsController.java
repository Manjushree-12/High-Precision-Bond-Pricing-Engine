package com.bondengine.demand.controller;

import com.bondengine.demand.dto.*;
import com.bondengine.demand.service.DemandAnalyticsService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demand")
public class DemandAnalyticsController {

    private final DemandAnalyticsService service;

    public DemandAnalyticsController(DemandAnalyticsService service) {
        this.service = service;
    }

    @PostMapping("/analyze")
    public DemandAnalysisResponse analyze(
            @Valid @RequestBody DemandAnalysisRequest request) {
        return service.analyze(request);
    }
}
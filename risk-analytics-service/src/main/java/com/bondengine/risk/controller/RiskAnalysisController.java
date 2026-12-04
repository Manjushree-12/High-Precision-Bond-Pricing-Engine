
package com.bondengine.risk.controller;

import com.bondengine.risk.dto.RiskAnalysisRequest;
import com.bondengine.risk.dto.RiskAnalysisResponse;
import com.bondengine.risk.service.RiskAnalysisService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk")
public class RiskAnalysisController {

    private final RiskAnalysisService riskAnalysisService;

    public RiskAnalysisController(RiskAnalysisService riskAnalysisService) {
        this.riskAnalysisService = riskAnalysisService;
    }

    @PostMapping("/analyze")
    public RiskAnalysisResponse analyze(
            @Valid @RequestBody RiskAnalysisRequest request) {

        return riskAnalysisService.analyze(request);
    }
}

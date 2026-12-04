
package com.bondengine.orchestrator.controller;

import com.bondengine.orchestrator.dto.*;
import com.bondengine.orchestrator.service.ValuationService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/valuations")
public class ValuationController {

    private final ValuationService valuationService;

    public ValuationController(ValuationService valuationService) {
        this.valuationService = valuationService;
    }

    @PostMapping("/calculate")
    public ValuationResponse calculate(
            @Valid @RequestBody ValuationRequest request) {

        return valuationService.calculate(request);
    }
}

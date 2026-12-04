
package com.bondengine.cashflow.controller;

import com.bondengine.cashflow.dto.CashFlowResponse;
import com.bondengine.cashflow.service.CashFlowService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cash-flows")
public class CashFlowController {

    private final CashFlowService cashFlowService;

    public CashFlowController(CashFlowService cashFlowService) {
        this.cashFlowService = cashFlowService;
    }

    @PostMapping("/generate/{bondId}")
    public List<CashFlowResponse> generateSchedule(
            @PathVariable Long bondId) {

        return cashFlowService.generateSchedule(bondId);
    }

    @GetMapping("/{bondId}")
    public List<CashFlowResponse> getCashFlows(
            @PathVariable Long bondId) {

        return cashFlowService.getCashFlows(bondId);
    }
}

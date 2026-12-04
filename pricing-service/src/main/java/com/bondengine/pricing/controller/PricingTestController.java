package com.bondengine.pricing.controller;

import com.bondengine.pricing.client.BondMasterClient;
import com.bondengine.pricing.client.CashFlowClient;
import com.bondengine.pricing.client.MarketDataClient;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/pricing/test")
public class PricingTestController {

    private final BondMasterClient bondMasterClient;
    private final CashFlowClient cashFlowClient;
    private final MarketDataClient marketDataClient;

    public PricingTestController(
            BondMasterClient bondMasterClient,
            CashFlowClient cashFlowClient,
            MarketDataClient marketDataClient) {
        this.bondMasterClient = bondMasterClient;
        this.cashFlowClient = cashFlowClient;
        this.marketDataClient = marketDataClient;
    }

    @GetMapping("/{bondId}")
    public Map<String, Object> testConnections(
            @PathVariable Long bondId,
            @RequestParam LocalDate valuationDate) throws Exception {

        var bond = bondMasterClient.getBond(bondId);

        var cashFlows = cashFlowClient.getCashFlows(bondId);

        var yield = marketDataClient.getYield(
                bond.getIsin(), valuationDate);

        return Map.of(
                "bond", bond,
                "cashFlows", cashFlows,
                "marketYield", yield
        );
    }
}
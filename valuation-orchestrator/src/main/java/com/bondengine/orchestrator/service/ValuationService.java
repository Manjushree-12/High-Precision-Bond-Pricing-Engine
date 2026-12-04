
package com.bondengine.orchestrator.service;

import com.bondengine.orchestrator.client.*;
import com.bondengine.orchestrator.dto.*;
import com.bondengine.orchestrator.entity.ValuationResult;
import com.bondengine.orchestrator.repository.ValuationResultRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ValuationService {

    private final PricingClient pricingClient;
    private final RiskClient riskClient;
    private final DemandClient demandClient;
    private final ValuationResultRepository repository;

    public ValuationService(
            PricingClient pricingClient,
            RiskClient riskClient,
            DemandClient demandClient,
            ValuationResultRepository repository) {

        this.pricingClient = pricingClient;
        this.riskClient = riskClient;
        this.demandClient = demandClient;
        this.repository = repository;
    }

    @Transactional
    public ValuationResponse calculate(ValuationRequest request) {

        // 1. Calculate bond price.
        PricingRequest pricingRequest = new PricingRequest();
        pricingRequest.setBondId(request.getBondId());
        pricingRequest.setValuationDate(request.getValuationDate());
        pricingRequest.setSettlementDate(request.getSettlementDate());
        pricingRequest.setDayCountConvention(
                request.getDayCountConvention());

        PricingResponse pricing =
                pricingClient.calculate(pricingRequest);

        // 2. Calculate risk metrics.
        RiskAnalysisRequest riskRequest = new RiskAnalysisRequest();
        riskRequest.setBondId(pricing.getBondId());
        riskRequest.setIsin(pricing.getIsin());
        riskRequest.setMarketYield(pricing.getMarketYield());
        riskRequest.setCouponFrequency(pricing.getCouponFrequency());
        riskRequest.setCashFlowValuations(
                pricing.getCashFlowValuations());

        RiskAnalysisResponse risk =
                riskClient.analyze(riskRequest);

        // 3. Calculate demand scenario.
        DemandAnalysisRequest demandRequest =
                new DemandAnalysisRequest();

        demandRequest.setBasePrice(pricing.getCleanPrice());
        demandRequest.setBaseDemand(request.getBaseDemand());
        demandRequest.setNewPrice(request.getNewPrice());
        demandRequest.setPriceElasticity(request.getPriceElasticity());

        DemandAnalysisResponse demand =
                demandClient.analyze(demandRequest);

        // 4. Combine results.
        LocalDateTime calculatedAt = LocalDateTime.now();

        ValuationResponse response = new ValuationResponse();
        response.setBondId(pricing.getBondId());
        response.setIsin(pricing.getIsin());
        response.setCalculatedAt(calculatedAt);
        response.setPricing(pricing);
        response.setRisk(risk);
        response.setDemand(demand);

        // 5. Save valuation for audit/history.
        ValuationResult result = new ValuationResult();

        result.setBondId(pricing.getBondId());
        result.setIsin(pricing.getIsin());
        result.setValuationDate(request.getValuationDate());
        result.setSettlementDate(request.getSettlementDate());
        result.setCalculatedAt(calculatedAt);

        result.setMarketYield(pricing.getMarketYield());
        result.setCleanPrice(pricing.getCleanPrice());
        result.setDirtyPrice(pricing.getDirtyPrice());
        result.setAccruedInterest(pricing.getAccruedInterest());

        result.setMacaulayDuration(risk.getMacaulayDuration());
        result.setModifiedDuration(risk.getModifiedDuration());
        result.setConvexity(risk.getConvexity());
        result.setDv01(risk.getDv01());

        result.setBaseDemand(demand.getBaseDemand());
        result.setNewPrice(demand.getNewPrice());
        result.setEstimatedDemand(demand.getEstimatedDemand());
        result.setPriceElasticity(demand.getPriceElasticity());
        result.setDemandChangePercentage(
                demand.getDemandChangePercentage());

        result.setDayCountConvention(request.getDayCountConvention());
        result.setCouponFrequency(pricing.getCouponFrequency());

        repository.save(result);

        return response;
    }
}

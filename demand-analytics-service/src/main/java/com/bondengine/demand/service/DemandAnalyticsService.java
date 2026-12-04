package com.bondengine.demand.service;

import com.bondengine.demand.calculator.DemandCalculator;
import com.bondengine.demand.dto.*;
import org.springframework.stereotype.Service;

@Service
public class DemandAnalyticsService {

    private final DemandCalculator calculator;

    public DemandAnalyticsService(DemandCalculator calculator) {
        this.calculator = calculator;
    }

    public DemandAnalysisResponse analyze(DemandAnalysisRequest request) {
        return calculator.calculate(request);
    }
}
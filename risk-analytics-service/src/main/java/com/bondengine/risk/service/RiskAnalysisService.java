
package com.bondengine.risk.service;

import com.bondengine.risk.calculator.RiskCalculator;
import com.bondengine.risk.dto.RiskAnalysisRequest;
import com.bondengine.risk.dto.RiskAnalysisResponse;

import org.springframework.stereotype.Service;

@Service
public class RiskAnalysisService {

    private final RiskCalculator riskCalculator;

    public RiskAnalysisService(RiskCalculator riskCalculator) {
        this.riskCalculator = riskCalculator;
    }

    public RiskAnalysisResponse analyze(RiskAnalysisRequest request) {
        return riskCalculator.calculate(request);
    }
}

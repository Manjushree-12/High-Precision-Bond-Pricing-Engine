
package com.bondengine.demand.calculator;

import com.bondengine.demand.dto.*;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Component
public class DemandCalculator {

    private static final MathContext MC =
            new MathContext(34, RoundingMode.HALF_UP);

    private static final int SCALE = 6;

    public DemandAnalysisResponse calculate(
            DemandAnalysisRequest request) {

        BigDecimal basePrice = request.getBasePrice();
        BigDecimal baseDemand = request.getBaseDemand();
        BigDecimal newPrice = request.getNewPrice();

        BigDecimal elasticity = request.getPriceElasticity();

        if (elasticity == null) {
            elasticity = new BigDecimal("-2.0");
        }

        if (basePrice == null || baseDemand == null || newPrice == null
                || basePrice.compareTo(BigDecimal.ZERO) <= 0
                || baseDemand.compareTo(BigDecimal.ZERO) <= 0
                || newPrice.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Price and demand values must be positive");
        }

        if (elasticity.compareTo(new BigDecimal("-10")) < 0
                || elasticity.compareTo(BigDecimal.ZERO) > 0) {

            throw new IllegalArgumentException(
                    "Price elasticity must be between -10 and 0");
        }

        BigDecimal priceChange = newPrice
                .subtract(basePrice, MC)
                .divide(basePrice, MC);

        BigDecimal demandChange = elasticity.multiply(priceChange, MC);

        BigDecimal estimatedDemand = baseDemand.multiply(
                BigDecimal.ONE.add(demandChange, MC), MC);

        if (estimatedDemand.compareTo(BigDecimal.ZERO) < 0) {
            estimatedDemand = BigDecimal.ZERO;
        }

        DemandAnalysisResponse response = new DemandAnalysisResponse();

        response.setBasePrice(basePrice);
        response.setNewPrice(newPrice);
        response.setBaseDemand(baseDemand);

        response.setEstimatedDemand(
                estimatedDemand.setScale(SCALE, RoundingMode.HALF_UP));

        response.setPriceChangePercentage(
                priceChange.multiply(new BigDecimal("100"), MC)
                        .setScale(SCALE, RoundingMode.HALF_UP));

        response.setDemandChangePercentage(
                demandChange.multiply(new BigDecimal("100"), MC)
                        .setScale(SCALE, RoundingMode.HALF_UP));

        response.setPriceElasticity(
                elasticity.setScale(SCALE, RoundingMode.HALF_UP));

        return response;
    }
}

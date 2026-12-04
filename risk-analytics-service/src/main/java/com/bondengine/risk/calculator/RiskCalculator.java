
package com.bondengine.risk.calculator;

import com.bondengine.risk.dto.*;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Component
public class RiskCalculator {

    private static final int SCALE = 12;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    private static final MathContext MC =
            new MathContext(34, RoundingMode.HALF_UP);

    private static final BigDecimal PV_TOLERANCE =
            new BigDecimal("0.00001");

    public RiskAnalysisResponse calculate(RiskAnalysisRequest request) {

        validateRequest(request);

        int frequency = getFrequency(request.getCouponFrequency());

        BigDecimal yield = request.getMarketYield()
                .divide(BigDecimal.valueOf(100), MC);

        BigDecimal periodicYield = yield.divide(
                BigDecimal.valueOf(frequency), MC);

        BigDecimal dirtyPrice = BigDecimal.ZERO;
        BigDecimal weightedTime = BigDecimal.ZERO;
        BigDecimal convexityNumerator = BigDecimal.ZERO;

        for (CashFlowRiskInput cf : request.getCashFlowValuations()) {

            BigDecimal pv = cf.getPresentValue();
            BigDecimal time = cf.getYearFraction();

            dirtyPrice = dirtyPrice.add(pv, MC);

            weightedTime = weightedTime.add(
                    pv.multiply(time, MC), MC);

            BigDecimal convexityTerm = time.multiply(
                    time.add(
                            BigDecimal.ONE.divide(
                                    BigDecimal.valueOf(frequency), MC),
                            MC),
                    MC
            );

            BigDecimal base = BigDecimal.ONE.add(periodicYield, MC);

            BigDecimal contribution = pv
                    .multiply(convexityTerm, MC)
                    .divide(base.multiply(base, MC), MC);

            convexityNumerator = convexityNumerator.add(
                    contribution, MC);
        }

        if (dirtyPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Total present value must be positive");
        }

        BigDecimal macaulayDuration =
                weightedTime.divide(dirtyPrice, MC);

        BigDecimal modifiedDuration =
                macaulayDuration.divide(
                        BigDecimal.ONE.add(periodicYield, MC), MC);

        BigDecimal convexity =
                convexityNumerator.divide(dirtyPrice, MC);

        BigDecimal dv01 = dirtyPrice
                .multiply(modifiedDuration, MC)
                .multiply(new BigDecimal("0.0001"), MC);

        RiskAnalysisResponse response = new RiskAnalysisResponse();

        response.setBondId(request.getBondId());
        response.setIsin(request.getIsin());

        response.setDirtyPrice(
                dirtyPrice.setScale(6, ROUNDING));

        response.setMacaulayDuration(
                macaulayDuration.setScale(SCALE, ROUNDING));

        response.setModifiedDuration(
                modifiedDuration.setScale(SCALE, ROUNDING));

        response.setConvexity(
                convexity.setScale(SCALE, ROUNDING));

        response.setDv01(
                dv01.setScale(6, ROUNDING));

        return response;
    }

    private void validateRequest(RiskAnalysisRequest request) {

        if (request == null) {
            throw new IllegalArgumentException(
                    "Risk analysis request is required");
        }

        if (request.getBondId() == null || request.getBondId() <= 0) {
            throw new IllegalArgumentException(
                    "Bond ID must be positive");
        }

        BigDecimal marketYield = request.getMarketYield();

        if (marketYield == null
                || marketYield.compareTo(BigDecimal.ZERO) <= 0
                || marketYield.compareTo(new BigDecimal("100")) > 0) {

            throw new IllegalArgumentException(
                    "Market yield must be greater than 0 and at most 100%");
        }

        if (request.getCashFlowValuations() == null
                || request.getCashFlowValuations().isEmpty()) {

            throw new IllegalArgumentException(
                    "At least one cash flow is required");
        }

        getFrequency(request.getCouponFrequency());

        for (CashFlowRiskInput cf : request.getCashFlowValuations()) {

            if (cf == null
                    || cf.getPaymentDate() == null
                    || cf.getCashFlowAmount() == null
                    || cf.getYearFraction() == null
                    || cf.getDiscountFactor() == null
                    || cf.getPresentValue() == null) {

                throw new IllegalArgumentException(
                        "Cash flow fields cannot be null");
            }

            if (cf.getCashFlowAmount().compareTo(BigDecimal.ZERO) <= 0
                    || cf.getYearFraction().compareTo(BigDecimal.ZERO) <= 0
                    || cf.getDiscountFactor().compareTo(BigDecimal.ZERO) <= 0
                    || cf.getDiscountFactor().compareTo(BigDecimal.ONE) > 0
                    || cf.getPresentValue().compareTo(BigDecimal.ZERO) <= 0) {

                throw new IllegalArgumentException(
                        "Cash flow values must be positive and discount factor cannot exceed 1");
            }

            BigDecimal expectedPV = cf.getCashFlowAmount()
                    .multiply(cf.getDiscountFactor(), MC);

            BigDecimal difference = expectedPV
                    .subtract(cf.getPresentValue())
                    .abs();

            if (difference.compareTo(PV_TOLERANCE) > 0) {
                throw new IllegalArgumentException(
                        "Present value does not match cash flow amount multiplied by discount factor");
            }
        }
    }

    private int getFrequency(String couponFrequency) {

        if (couponFrequency == null) {
            return 1;
        }

        return switch (couponFrequency) {
            case "ANNUAL" -> 1;
            case "SEMI_ANNUAL" -> 2;
            case "QUARTERLY" -> 4;
            default -> throw new IllegalArgumentException(
                    "Unsupported coupon frequency");
        };
    }
}

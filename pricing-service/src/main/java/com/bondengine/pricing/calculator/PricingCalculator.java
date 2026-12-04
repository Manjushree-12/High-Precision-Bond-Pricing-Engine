
package com.bondengine.pricing.calculator;

import com.bondengine.pricing.client.ConventionClient;
import com.bondengine.pricing.dto.*;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class PricingCalculator {

    private final ConventionClient conventionClient;

    private static final int SCALE = 12;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    // Higher internal precision for financial calculations.
    private static final MathContext MC =
            new MathContext(34, RoundingMode.HALF_UP);

    private static final BigDecimal EPSILON =
            BigDecimal.ONE.scaleByPowerOfTen(-36);

    public PricingCalculator(ConventionClient conventionClient) {
        this.conventionClient = conventionClient;
    }

    public PricingResponse calculatePrice(
            BondResponse bond,
            List<CashFlowResponse> cashFlows,
            BigDecimal marketYield,
            LocalDate settlementDate,
            String dayCountConvention) throws Exception {
           if (bond == null) {
    throw new IllegalArgumentException("Bond is required");
}

if (cashFlows == null || cashFlows.isEmpty()) {
    throw new IllegalArgumentException(
            "At least one cash flow is required");
}


if (marketYield == null) {
    throw new IllegalArgumentException("Market yield is required");
}

if (settlementDate == null) {
    throw new IllegalArgumentException("Settlement date is required");
}

if (dayCountConvention == null || dayCountConvention.isBlank()) {
    throw new IllegalArgumentException(
            "Day count convention is required");
}
        int frequency = getFrequency(bond.getCouponFrequency());

        BigDecimal periodicYield = marketYield
                .divide(BigDecimal.valueOf(100L * frequency), MC);

        if (periodicYield.compareTo(BigDecimal.ZERO) < 0) {
    throw new IllegalArgumentException(
            "Periodic yield cannot be negative");
}

        BigDecimal dirtyPrice = BigDecimal.ZERO;
        List<CashFlowValuation> valuations = new ArrayList<>();

        for (CashFlowResponse cashFlow : cashFlows) {

            LocalDate paymentDate = cashFlow.getPaymentDate();

            if (!paymentDate.isAfter(settlementDate)) {
                continue;
            }

            BigDecimal yearFraction = calculateYearFraction(
                    bond,
                    cashFlows,
                    settlementDate,
                    paymentDate,
                    dayCountConvention
            );

            if (yearFraction.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(
                        "Year fraction cannot be negative");
            }

            BigDecimal exponent = yearFraction
                    .multiply(BigDecimal.valueOf(frequency), MC);

            BigDecimal discountFactor =
                    calculateDiscountFactor(periodicYield, exponent);

            BigDecimal presentValue = cashFlow.getTotalAmount()
                    .multiply(discountFactor, MC)
                    .setScale(SCALE, ROUNDING);

            dirtyPrice = dirtyPrice.add(presentValue, MC);

            CashFlowValuation valuation = new CashFlowValuation();
            valuation.setPaymentDate(paymentDate);
            valuation.setCashFlowAmount(cashFlow.getTotalAmount());
            valuation.setYearFraction(yearFraction);
            valuation.setDiscountFactor(discountFactor);
            valuation.setPresentValue(presentValue);

            valuations.add(valuation);
        }
        if (valuations.isEmpty()) {
            throw new IllegalArgumentException(
                    "No future cash flows exist after settlement date");
        }

        BigDecimal accruedInterest = calculateAccruedInterest(
                bond, cashFlows, settlementDate, dayCountConvention);

        BigDecimal cleanPrice = dirtyPrice.subtract(accruedInterest, MC);

        PricingResponse response = new PricingResponse();
        response.setBondId(bond.getBondId());
        response.setIsin(bond.getIsin());
        response.setMarketYield(marketYield);
        response.setDirtyPrice(dirtyPrice.setScale(6, ROUNDING));
        response.setAccruedInterest(accruedInterest.setScale(6, ROUNDING));
        response.setCleanPrice(cleanPrice.setScale(6, ROUNDING));
        response.setCashFlowValuations(valuations);

        return response;
    }

    // Calculates 1 / (1 + periodicYield)^exponent
    // without converting values to double.
    private BigDecimal calculateDiscountFactor(
            BigDecimal periodicYield,
            BigDecimal exponent) {

        BigDecimal base = BigDecimal.ONE.add(periodicYield, MC);

        BigDecimal logarithm = bigDecimalLog(base);

        BigDecimal power = logarithm
                .multiply(exponent, MC)
                .negate();

        return bigDecimalExp(power).setScale(SCALE, ROUNDING);
    }

    // Natural logarithm using:
    // ln(x) = 2 * (z + z^3/3 + z^5/5 + ...)
    // where z = (x - 1) / (x + 1).
    private BigDecimal bigDecimalLog(BigDecimal value) {

        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Logarithm input must be positive");
        }

        BigDecimal numerator = value.subtract(BigDecimal.ONE, MC);
        BigDecimal denominator = value.add(BigDecimal.ONE, MC);

        BigDecimal z = numerator.divide(denominator, MC);
        BigDecimal zSquared = z.multiply(z, MC);

        BigDecimal term = z;
        BigDecimal sum = z;

        for (int i = 3; i < 10001; i += 2) {

            term = term.multiply(zSquared, MC);

            BigDecimal addition = term.divide(
                    BigDecimal.valueOf(i), MC);

            sum = sum.add(addition, MC);

            if (addition.abs().compareTo(EPSILON) < 0) {
                break;
            }
        }

        return sum.multiply(BigDecimal.valueOf(2), MC);
    }

    // Exponential using range reduction and Taylor series.
    private BigDecimal bigDecimalExp(BigDecimal value) {

        BigDecimal reduced = value;
        int squarings = 0;

        while (reduced.abs().compareTo(
                new BigDecimal("0.5")) > 0) {

            reduced = reduced.divide(BigDecimal.valueOf(2), MC);
            squarings++;
        }

        BigDecimal sum = BigDecimal.ONE;
        BigDecimal term = BigDecimal.ONE;

        for (int i = 1; i <= 1000; i++) {

            term = term.multiply(reduced, MC)
                    .divide(BigDecimal.valueOf(i), MC);

            sum = sum.add(term, MC);

            if (term.abs().compareTo(EPSILON) < 0) {
                break;
            }
        }

        for (int i = 0; i < squarings; i++) {
            sum = sum.multiply(sum, MC);
        }

        return sum;
    }

    private BigDecimal calculateYearFraction(
            BondResponse bond,
            List<CashFlowResponse> cashFlows,
            LocalDate startDate,
            LocalDate endDate,
            String convention) throws Exception {

        if (!"ACT_ACT_ICMA".equals(convention)) {

            DayCountRequest request = new DayCountRequest();
            request.setStartDate(startDate);
            request.setEndDate(endDate);
            request.setConvention(convention);

            return conventionClient
                    .calculateYearFraction(request)
                    .getYearFraction();
        }

        List<LocalDate> couponDates = new ArrayList<>();
        couponDates.add(bond.getIssueDate());

        for (CashFlowResponse cf : cashFlows) {
            if (cf.getCouponAmount().compareTo(BigDecimal.ZERO) > 0) {
                couponDates.add(cf.getContractualDate());
            }
        }

        couponDates.add(bond.getMaturityDate());

        couponDates = couponDates.stream()
                .distinct()
                .sorted()
                .toList();

        BigDecimal totalYearFraction = BigDecimal.ZERO;
        LocalDate currentDate = startDate;

        while (currentDate.isBefore(endDate)) {

            LocalDate referenceStart = null;
            LocalDate referenceEnd = null;

            for (LocalDate date : couponDates) {

                if (!date.isAfter(currentDate)) {
                    referenceStart = date;
                } else {
                    referenceEnd = date;
                    break;
                }
            }

            if (referenceStart == null || referenceEnd == null) {

                DayCountRequest extensionRequest = new DayCountRequest();
                extensionRequest.setStartDate(currentDate);
                extensionRequest.setEndDate(endDate);
                extensionRequest.setConvention("ACT_ACT_ISDA");

                totalYearFraction = totalYearFraction.add(
                        conventionClient
                                .calculateYearFraction(extensionRequest)
                                .getYearFraction()
                );

                break;
            }

            LocalDate segmentEnd = endDate.isBefore(referenceEnd)
                    ? endDate
                    : referenceEnd;

            DayCountRequest request = new DayCountRequest();
            request.setStartDate(currentDate);
            request.setEndDate(segmentEnd);
            request.setConvention("ACT_ACT_ICMA");
            request.setReferencePeriodStart(referenceStart);
            request.setReferencePeriodEnd(referenceEnd);
            request.setCouponFrequency(bond.getCouponFrequency());

            DayCountResponse response =
                    conventionClient.calculateYearFraction(request);

            totalYearFraction = totalYearFraction.add(
                    response.getYearFraction()
            );

            currentDate = segmentEnd;
        }

        return totalYearFraction;
    }

    private void setReferencePeriod(
            DayCountRequest request,
            BondResponse bond,
            List<CashFlowResponse> cashFlows,
            LocalDate referenceDate,
            String convention) {

        if (!"ACT_ACT_ICMA".equals(convention)) {
            return;
        }

        CashFlowResponse previous = null;
        CashFlowResponse next = null;

        for (CashFlowResponse cf : cashFlows) {

            if (cf.getCouponAmount().compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }

            LocalDate date = cf.getContractualDate();

            if (!date.isAfter(referenceDate)) {
                if (previous == null ||
                        date.isAfter(previous.getContractualDate())) {
                    previous = cf;
                }
            } else {
                if (next == null ||
                        date.isBefore(next.getContractualDate())) {
                    next = cf;
                }
            }
        }

        if (previous == null || next == null) {
            throw new IllegalArgumentException(
                    "Cannot determine ICMA reference coupon period");
        }

        request.setReferencePeriodStart(previous.getContractualDate());
        request.setReferencePeriodEnd(next.getContractualDate());
        request.setCouponFrequency(bond.getCouponFrequency());
    }

    private BigDecimal calculateAccruedInterest(
            BondResponse bond,
            List<CashFlowResponse> cashFlows,
            LocalDate settlementDate,
            String convention) throws Exception {

        if ("ZERO_COUPON".equals(bond.getBondType())) {
            return BigDecimal.ZERO;
        }

        CashFlowResponse previous = null;
        CashFlowResponse next = null;

        for (CashFlowResponse cf : cashFlows) {

            if (cf.getCouponAmount().compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }

            LocalDate date = cf.getContractualDate();

            if (!date.isAfter(settlementDate)) {
                if (previous == null ||
                        date.isAfter(previous.getContractualDate())) {
                    previous = cf;
                }
            } else {
                if (next == null ||
                        date.isBefore(next.getContractualDate())) {
                    next = cf;
                }
            }
        }

        if (previous == null || next == null) {
            return BigDecimal.ZERO;
        }

        DayCountRequest accruedRequest = new DayCountRequest();
        accruedRequest.setStartDate(previous.getContractualDate());
        accruedRequest.setEndDate(settlementDate);
        accruedRequest.setConvention(convention);

        setReferencePeriod(
                accruedRequest, bond, cashFlows, settlementDate, convention);

        DayCountResponse accruedDays =
                conventionClient.calculateYearFraction(accruedRequest);

        DayCountRequest periodRequest = new DayCountRequest();
        periodRequest.setStartDate(previous.getContractualDate());
        periodRequest.setEndDate(next.getContractualDate());
        periodRequest.setConvention(convention);

        setReferencePeriod(
                periodRequest, bond, cashFlows,
                previous.getContractualDate(), convention);

        DayCountResponse periodDays =
                conventionClient.calculateYearFraction(periodRequest);

        BigDecimal accruedFraction = accruedDays.getYearFraction()
                .divide(periodDays.getYearFraction(), MC);

        return next.getCouponAmount()
                .multiply(accruedFraction, MC)
                .setScale(SCALE, ROUNDING);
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

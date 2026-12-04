
package com.bondengine.convention.calculator;

import com.bondengine.convention.dto.DayCountRequest;
import com.bondengine.convention.dto.DayCountResponse;
import com.bondengine.convention.enums.DayCountConvention;
import com.bondengine.convention.enums.CouponFrequency;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Year;
import java.time.temporal.ChronoUnit;

@Component
public class DayCountCalculator {

    private static final int SCALE = 12;

    public DayCountResponse calculate(DayCountRequest request) {

        LocalDate start = request.getStartDate();
        LocalDate end = request.getEndDate();

        if (!start.isBefore(end)) {
            throw new IllegalArgumentException(
                    "Start date must be before end date"
            );
        }

        long actualDays = ChronoUnit.DAYS.between(start, end);

        DayCountConvention convention = request.getConvention();

        BigDecimal yearFraction;
        String details;

        switch (convention) {

            case ACT_360:
                yearFraction = divide(actualDays, 360);
                details = actualDays + " / 360";
                break;

            case ACT_365_FIXED:
                yearFraction = divide(actualDays, 365);
                details = actualDays + " / 365";
                break;

            case ACT_ACT_ISDA:
                yearFraction = calculateActActIsda(start, end);
                details = "Actual/Actual ISDA: days split by calendar year";
                break;

            case THIRTY_E_360:
                long days30E = calculate30E360(start, end);
                yearFraction = divide(days30E, 360);
                details = "30E/360 adjusted days: " + days30E + " / 360";
                break;

            case THIRTY_360_US:
                long daysUS = calculate30US360(start, end);
                yearFraction = divide(daysUS, 360);
                details = "30/360 US adjusted days: " + daysUS + " / 360";
                break;

            case THIRTY_E_360_ISDA:
                long daysISDA = calculate30E360ISDA(
                        start, end, request.getMaturityDate()
                );
                yearFraction = divide(daysISDA, 360);
                details = "30E/360 ISDA adjusted days: "
                        + daysISDA + " / 360";
                break;

            case ACT_ACT_ICMA:
                yearFraction = calculateActActICMA(request);
                details = "Actual/Actual ICMA using reference coupon period";
                break;

            case ACT_365L:
                int denominator = getAct365LDenominator(request);
                yearFraction = divide(actualDays, denominator);
                details = "ACT/365L: " + actualDays + " / " + denominator;
                break;

            default:
                throw new UnsupportedOperationException(
                        "Unsupported convention: " + convention
                );
        }

        DayCountResponse response = new DayCountResponse();
        response.setActualDays(actualDays);
        response.setYearFraction(
                yearFraction.setScale(SCALE, RoundingMode.HALF_UP)
        );
        response.setConvention(convention.name());
        response.setCalculationDetails(details);

        return response;
    }

    private BigDecimal divide(long numerator, long denominator) {
        return BigDecimal.valueOf(numerator).divide(
                BigDecimal.valueOf(denominator),
                SCALE,
                RoundingMode.HALF_UP
        );
    }

    // ACT/ACT ISDA
    private BigDecimal calculateActActIsda(
            LocalDate start,
            LocalDate end
    ) {
        BigDecimal result = BigDecimal.ZERO;
        LocalDate current = start;

        while (current.isBefore(end)) {

            LocalDate nextYear = LocalDate.of(
                    current.getYear() + 1, 1, 1
            );

            LocalDate segmentEnd = end.isBefore(nextYear)
                    ? end : nextYear;

            long days = ChronoUnit.DAYS.between(current, segmentEnd);

            int denominator = Year.isLeap(current.getYear()) ? 366 : 365;

            result = result.add(divide(days, denominator));
            current = segmentEnd;
        }

        return result.setScale(SCALE, RoundingMode.HALF_UP);
    }

    // 30E/360
    private long calculate30E360(LocalDate start, LocalDate end) {

        int startDay = Math.min(start.getDayOfMonth(), 30);
        int endDay = Math.min(end.getDayOfMonth(), 30);

        return (end.getYear() - start.getYear()) * 360L
                + (end.getMonthValue() - start.getMonthValue()) * 30L
                + (endDay - startDay);
    }

    // 30/360 US (NASD-style)
    private long calculate30US360(LocalDate start, LocalDate end) {

        int startDay = start.getDayOfMonth();
        int endDay = end.getDayOfMonth();

        boolean startLastFeb = start.getMonthValue() == 2
                && startDay == start.lengthOfMonth();

        boolean endLastFeb = end.getMonthValue() == 2
                && endDay == end.lengthOfMonth();

        if (startLastFeb) {
            startDay = 30;
        }

        if (endLastFeb && startLastFeb) {
            endDay = 30;
        }

        if (endDay == 31 && startDay >= 30) {
            endDay = 30;
        }

        if (startDay == 31) {
            startDay = 30;
        }

        if (endDay == 31 && startDay < 30) {
            endDay = 1;
            end = end.plusMonths(1);
        }

        return (end.getYear() - start.getYear()) * 360L
                + (end.getMonthValue() - start.getMonthValue()) * 30L
                + (endDay - startDay);
    }

    // 30E/360 ISDA
    private long calculate30E360ISDA(
            LocalDate start,
            LocalDate end,
            LocalDate maturityDate
    ) {
        if (maturityDate == null) {
            throw new IllegalArgumentException(
                    "Maturity date is required for 30E/360 ISDA"
            );
        }

        int startDay = start.getDayOfMonth();
        int endDay = end.getDayOfMonth();

        boolean startLastFeb = start.getMonthValue() == 2
                && startDay == start.lengthOfMonth();

        boolean endLastFeb = end.getMonthValue() == 2
                && endDay == end.lengthOfMonth();

        if (startLastFeb) {
            startDay = 30;
        }

        if (endLastFeb && !end.equals(maturityDate)) {
            endDay = 30;
        }

        if (startDay == 31) {
            startDay = 30;
        }

        if (endDay == 31) {
            endDay = 30;
        }

        return (end.getYear() - start.getYear()) * 360L
                + (end.getMonthValue() - start.getMonthValue()) * 30L
                + (endDay - startDay);
    }

    // ACT/ACT ICMA: supports accrual periods contained in one
    // supplied reference coupon period.
    private BigDecimal calculateActActICMA(DayCountRequest request) {

        LocalDate start = request.getStartDate();
        LocalDate end = request.getEndDate();
        LocalDate refStart = request.getReferencePeriodStart();
        LocalDate refEnd = request.getReferencePeriodEnd();

        CouponFrequency frequency = request.getCouponFrequency();

        validateReferencePeriod(refStart, refEnd, frequency);

        if (start.isBefore(refStart) || end.isAfter(refEnd)) {
            throw new IllegalArgumentException(
                    "For this ICMA calculation, accrual dates must be "
                            + "within the supplied reference coupon period"
            );
        }

        long accrualDays = ChronoUnit.DAYS.between(start, end);
        long referenceDays = ChronoUnit.DAYS.between(refStart, refEnd);

        BigDecimal denominator = BigDecimal.valueOf(referenceDays)
                .multiply(BigDecimal.valueOf(
                        frequency.getPaymentsPerYear()
                ));

        return BigDecimal.valueOf(accrualDays)
                .divide(denominator, SCALE, RoundingMode.HALF_UP);
    }

    // ACT/365L
    private int getAct365LDenominator(DayCountRequest request) {

        LocalDate start = request.getStartDate();
        LocalDate end = request.getEndDate();

        LocalDate refStart = request.getReferencePeriodStart();
        LocalDate refEnd = request.getReferencePeriodEnd();

        CouponFrequency frequency = request.getCouponFrequency();

        validateReferencePeriod(refStart, refEnd, frequency);

        if (frequency == CouponFrequency.ANNUAL) {
            return containsLeapDay(start, end) ? 366 : 365;
        }

        return Year.isLeap(refEnd.getYear()) ? 366 : 365;
    }

    private void validateReferencePeriod(
            LocalDate refStart,
            LocalDate refEnd,
            CouponFrequency frequency
    ) {
        if (refStart == null || refEnd == null || frequency == null) {
            throw new IllegalArgumentException(
                    "Reference period start, reference period end "
                            + "and coupon frequency are required"
            );
        }

        if (!refStart.isBefore(refEnd)) {
            throw new IllegalArgumentException(
                    "Reference period start must be before reference period end"
            );
        }
    }

    private boolean containsLeapDay(LocalDate start, LocalDate end) {

        for (int year = start.getYear(); year <= end.getYear(); year++) {

            if (Year.isLeap(year)) {
                LocalDate leapDay = LocalDate.of(year, 2, 29);

                if (!leapDay.isBefore(start) && leapDay.isBefore(end)) {
                    return true;
                }
            }
        }

        return false;
    }
}

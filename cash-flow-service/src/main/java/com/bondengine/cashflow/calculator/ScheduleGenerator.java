
package com.bondengine.cashflow.calculator;

import com.bondengine.cashflow.client.ConventionClient;
import com.bondengine.cashflow.dto.BondResponse;
import com.bondengine.cashflow.entity.CashFlow;
import com.bondengine.cashflow.enums.CashFlowType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.bondengine.cashflow.client.ConventionClient;
import com.bondengine.cashflow.dto.BusinessDayRequest;
import com.bondengine.cashflow.dto.BusinessDayResponse;

@Component
public class ScheduleGenerator {

private final CouponCalculator couponCalculator;
private final ConventionClient conventionClient;

public ScheduleGenerator(
        CouponCalculator couponCalculator,
        ConventionClient conventionClient) {

    this.couponCalculator = couponCalculator;
    this.conventionClient = conventionClient;
}

    public List<CashFlow> generateSchedule(BondResponse bond) {

        if (bond.getIssueDate() == null ||
                bond.getMaturityDate() == null ||
                !bond.getMaturityDate().isAfter(bond.getIssueDate())) {
            throw new IllegalArgumentException("Invalid bond dates");
        }

        List<CashFlow> cashFlows = new ArrayList<>();

        BigDecimal couponAmount =
                couponCalculator.calculateCoupon(bond);

        LocalDate maturityDate = bond.getMaturityDate();

        if ("ZERO_COUPON".equals(bond.getBondType())) {
            cashFlows.add(createCashFlow(
                    bond,
                    maturityDate,
                    BigDecimal.ZERO,
                    bond.getFaceValue(),
                    CashFlowType.PRINCIPAL
            ));
             validateSchedule(cashFlows, bond);
            return cashFlows;
        }

        int months = switch (bond.getCouponFrequency()) {
            case "ANNUAL" -> 12;
            case "SEMI_ANNUAL" -> 6;
            case "QUARTERLY" -> 3;
            default -> throw new IllegalArgumentException(
                    "Unsupported coupon frequency"
            );
        };

        LocalDate paymentDate =
                maturityDate.minusMonths(months);

        while (paymentDate.isAfter(bond.getIssueDate())) {

            cashFlows.add(createCashFlow(
                    bond,
                    paymentDate,
                    couponAmount,
                    BigDecimal.ZERO,
                    CashFlowType.COUPON
            ));

            paymentDate = paymentDate.minusMonths(months);
        }

        cashFlows.add(createCashFlow(
                bond,
                maturityDate,
                couponAmount,
                bond.getFaceValue(),
                CashFlowType.COUPON_AND_PRINCIPAL
        ));

        cashFlows.sort(
                (first, second) ->
                        first.getPaymentDate()
                                .compareTo(second.getPaymentDate())
        );

        return cashFlows;
    }

    
private CashFlow createCashFlow(
        BondResponse bond,
        LocalDate date,
        BigDecimal coupon,
        BigDecimal principal,
        CashFlowType type
) {
    BusinessDayRequest request = new BusinessDayRequest();
    request.setDate(date);
    request.setConvention("FOLLOWING");
    request.setCalendarCode("INDIA");

    BusinessDayResponse adjusted =
            conventionClient.adjustDate(request);

    CashFlow cashFlow = new CashFlow();

    cashFlow.setBondId(bond.getBondId());
    cashFlow.setIsin(bond.getIsin());

    // Original contractual payment date
    cashFlow.setContractualDate(date);

    // Adjusted payment date
    cashFlow.setPaymentDate(adjusted.getAdjustedDate());

    cashFlow.setCouponAmount(coupon);
    cashFlow.setPrincipalAmount(principal);
    cashFlow.setTotalAmount(coupon.add(principal));
    cashFlow.setCashFlowType(type);

    return cashFlow;
}

private void validateSchedule(List<CashFlow> cashFlows, BondResponse bond) {

    if (cashFlows == null || cashFlows.isEmpty()) {
        throw new IllegalArgumentException(
                "Cash-flow schedule cannot be empty"
        );
    }

    LocalDate previousPaymentDate = null;
    int principalPaymentCount = 0;
    BigDecimal totalPrincipal = BigDecimal.ZERO;

    for (CashFlow cashFlow : cashFlows) {

        // 1. Contractual date must be within the bond's lifetime
        LocalDate contractualDate = cashFlow.getContractualDate();

        if (contractualDate.isBefore(bond.getIssueDate())
                || contractualDate.isAfter(bond.getMaturityDate())) {
            throw new IllegalArgumentException(
                    "Contractual cash-flow date is outside the bond's lifetime"
            );
        }

        // 2. Payment dates must be strictly increasing
        LocalDate paymentDate = cashFlow.getPaymentDate();

        if (previousPaymentDate != null
                && !paymentDate.isAfter(previousPaymentDate)) {
            throw new IllegalArgumentException(
                    "Payment dates must be strictly increasing"
            );
        }

        previousPaymentDate = paymentDate;

        // 3. Count principal repayments
        if (cashFlow.getPrincipalAmount().compareTo(BigDecimal.ZERO) > 0) {
            principalPaymentCount++;

            totalPrincipal = totalPrincipal.add(
                    cashFlow.getPrincipalAmount()
            );

            if (!contractualDate.equals(bond.getMaturityDate())) {
                throw new IllegalArgumentException(
                        "Principal must be repaid at maturity"
                );
            }
        }
    }

    // 4. Principal must be repaid exactly once
    if (principalPaymentCount != 1) {
        throw new IllegalArgumentException(
                "Exactly one principal repayment is required"
        );
    }

    // 5. Total principal must equal face value
    if (totalPrincipal.compareTo(bond.getFaceValue()) != 0) {
        throw new IllegalArgumentException(
                "Total principal repayment must equal bond face value"
        );
    }
}

}

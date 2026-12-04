
package com.bondengine.pricing.calculator;

import com.bondengine.pricing.client.ConventionClient;
import com.bondengine.pricing.dto.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PricingCalculatorTest {

    private ConventionClient conventionClient;
    private PricingCalculator calculator;

    @BeforeEach
    void setUp() {
        conventionClient = mock(ConventionClient.class);
        calculator = new PricingCalculator(conventionClient);
    }

    @Test
    void zeroCouponBondShouldHaveNoAccruedInterest() throws Exception {

        BondResponse bond = createZeroCouponBond();

        CashFlowResponse cashFlow = new CashFlowResponse();
        cashFlow.setPaymentDate(LocalDate.of(2031, 1, 1));
        cashFlow.setContractualDate(LocalDate.of(2031, 1, 1));
        cashFlow.setCouponAmount(BigDecimal.ZERO);
        cashFlow.setPrincipalAmount(new BigDecimal("10000"));
        cashFlow.setTotalAmount(new BigDecimal("10000"));

        when(conventionClient.calculateYearFraction(any()))
                .thenReturn(createDayCountResponse("4.076712328767"));

        PricingResponse response = calculator.calculatePrice(
                bond,
                List.of(cashFlow),
                new BigDecimal("9"),
                LocalDate.of(2026, 12, 4),
                "ACT_ACT_ISDA"
        );

        assertEquals(
                0,
                response.getAccruedInterest().compareTo(BigDecimal.ZERO)
        );

        assertTrue(response.getDirtyPrice().compareTo(BigDecimal.ZERO) > 0);

        assertEquals(1, response.getCashFlowValuations().size());
    }

    @Test
    void higherYieldShouldProduceLowerBondPrice() throws Exception {

        BondResponse bond = createZeroCouponBond();

        CashFlowResponse cashFlow = new CashFlowResponse();
        cashFlow.setPaymentDate(LocalDate.of(2031, 1, 1));
        cashFlow.setContractualDate(LocalDate.of(2031, 1, 1));
        cashFlow.setCouponAmount(BigDecimal.ZERO);
        cashFlow.setTotalAmount(new BigDecimal("10000"));

        when(conventionClient.calculateYearFraction(any()))
                .thenReturn(createDayCountResponse("5.0"));

        PricingResponse lowYield = calculator.calculatePrice(
                bond,
                List.of(cashFlow),
                new BigDecimal("7"),
                LocalDate.of(2026, 1, 1),
                "ACT_ACT_ISDA"
        );

        PricingResponse highYield = calculator.calculatePrice(
                bond,
                List.of(cashFlow),
                new BigDecimal("10"),
                LocalDate.of(2026, 1, 1),
                "ACT_ACT_ISDA"
        );

        assertTrue(
                lowYield.getDirtyPrice()
                        .compareTo(highYield.getDirtyPrice()) > 0
        );
    }

    @Test
    void discountFactorShouldBeLessThanOneForPositiveYield()
            throws Exception {

        BondResponse bond = createZeroCouponBond();

        CashFlowResponse cashFlow = new CashFlowResponse();
        cashFlow.setPaymentDate(LocalDate.of(2031, 1, 1));
        cashFlow.setContractualDate(LocalDate.of(2031, 1, 1));
        cashFlow.setCouponAmount(BigDecimal.ZERO);
        cashFlow.setTotalAmount(new BigDecimal("10000"));

        when(conventionClient.calculateYearFraction(any()))
                .thenReturn(createDayCountResponse("5.0"));

        PricingResponse response = calculator.calculatePrice(
                bond,
                List.of(cashFlow),
                new BigDecimal("9"),
                LocalDate.of(2026, 1, 1),
                "ACT_ACT_ISDA"
        );

        BigDecimal discountFactor =
                response.getCashFlowValuations()
                        .get(0)
                        .getDiscountFactor();

        assertTrue(discountFactor.compareTo(BigDecimal.ONE) < 0);
        assertTrue(discountFactor.compareTo(BigDecimal.ZERO) > 0);
    }

    private BondResponse createZeroCouponBond() {

        BondResponse bond = new BondResponse();

        bond.setBondId(6L);
        bond.setIsin("INE006A01036");
        bond.setFaceValue(new BigDecimal("10000"));
        bond.setCouponRate(BigDecimal.ZERO);
        bond.setCouponFrequency(null);
        bond.setIssueDate(LocalDate.of(2026, 1, 1));
        bond.setMaturityDate(LocalDate.of(2031, 1, 1));
        bond.setBondType("ZERO_COUPON");
        bond.setStatus("ACTIVE");

        return bond;
    }

    private DayCountResponse createDayCountResponse(String fraction) {

        DayCountResponse response = new DayCountResponse();

        response.setYearFraction(new BigDecimal(fraction));

        return response;
    }
}

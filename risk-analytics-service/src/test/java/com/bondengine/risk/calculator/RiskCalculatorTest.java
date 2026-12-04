
package com.bondengine.risk.calculator;

import com.bondengine.risk.dto.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.math.RoundingMode;
import static org.junit.jupiter.api.Assertions.*;

class RiskCalculatorTest {

    private RiskCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new RiskCalculator();
    }

    @Test
    void shouldCalculateZeroCouponRisk() {

        RiskAnalysisRequest request = createRequest(
                6L, "9.0", null,
                List.of(createCashFlow(
                        "2031-01-01",
                        "10000",
                        "4.076712328767",
                        "0.703757335082",
                        "7037.573350820000"
                ))
        );

        RiskAnalysisResponse response = calculator.calculate(request);

        assertEquals(0, response.getDirtyPrice()
                .compareTo(new BigDecimal("7037.573351")));

        assertEquals(0, response.getMacaulayDuration()
                .compareTo(new BigDecimal("4.076712328767")));

        assertTrue(response.getModifiedDuration()
                .compareTo(BigDecimal.ZERO) > 0);

        assertTrue(response.getConvexity()
                .compareTo(BigDecimal.ZERO) > 0);

        assertTrue(response.getDv01()
                .compareTo(BigDecimal.ZERO) > 0);
    }

    @Test
    void shouldCalculateCorporateBondRisk() {

        RiskAnalysisRequest request = createRequest(
                5L, "9.0", "SEMI_ANNUAL",
                List.of(
                        createCashFlow(
                                "2027-01-01", "400",
                                "0.076086956522",
                                "0.993324161390",
                                "397.329664556000"
                        ),
                        createCashFlow(
                                "2027-07-01", "400",
                                "0.576086956522",
                                "0.950549436736",
                                "380.219774694400"
                        ),
                        createCashFlow(
                                "2031-01-01", "10400",
                                "4.076086956522",
                                "0.698490776548",
                                "7264.304076099200"
                        )
                )
        );

        RiskAnalysisResponse response = calculator.calculate(request);

        assertEquals(0, response.getDirtyPrice()
                .compareTo(new BigDecimal("8041.853515")));

        assertTrue(response.getMacaulayDuration()
                .compareTo(BigDecimal.ZERO) > 0);

        assertTrue(response.getModifiedDuration()
                .compareTo(response.getMacaulayDuration()) < 0);

        assertTrue(response.getConvexity()
                .compareTo(BigDecimal.ZERO) > 0);
    }

    @Test
    void modifiedDurationShouldBeLessThanMacaulayDuration() {

        RiskAnalysisResponse response = calculator.calculate(
                createRequest(
                        6L, "9.0", null,
                        List.of(createCashFlow(
                                "2031-01-01", "10000",
                                "4.0", "0.708425152",
                                "7084.25152"
                        ))
                )
        );

        assertTrue(response.getModifiedDuration()
                .compareTo(response.getMacaulayDuration()) < 0);
    }

    @Test
    void shouldRejectInvalidYield() {

        RiskAnalysisRequest request = createRequest(
                6L, "0", null,
                List.of(createCashFlow(
                        "2031-01-01", "10000",
                        "4.0", "0.7", "7000"
                ))
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculate(request)
        );
    }

    @Test
    void shouldRejectInconsistentPresentValue() {

        RiskAnalysisRequest request = createRequest(
                6L, "9.0", null,
                List.of(createCashFlow(
                        "2031-01-01", "10000",
                        "4.0", "0.7", "8000"
                ))
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculate(request)
        );
    }

    private RiskAnalysisRequest createRequest(
            Long bondId,
            String yield,
            String frequency,
            List<CashFlowRiskInput> cashFlows) {

        RiskAnalysisRequest request = new RiskAnalysisRequest();

        request.setBondId(bondId);
        request.setIsin("TEST_ISIN");
        request.setMarketYield(new BigDecimal(yield));
        request.setCouponFrequency(frequency);
        request.setCashFlowValuations(cashFlows);

        return request;
    }

    private CashFlowRiskInput createCashFlow(
            String date,
            String amount,
            String yearFraction,
            String discountFactor,
            String presentValue) {

        CashFlowRiskInput cf = new CashFlowRiskInput();

        cf.setPaymentDate(LocalDate.parse(date));
        cf.setCashFlowAmount(new BigDecimal(amount));
        cf.setYearFraction(new BigDecimal(yearFraction));
        cf.setDiscountFactor(new BigDecimal(discountFactor));
        cf.setPresentValue(new BigDecimal(presentValue));

        return cf;
    }
@Test
void shouldMaintainDv01Consistency() {

    RiskAnalysisResponse response = calculator.calculate(
            createRequest(
                    5L, "9.0", "SEMI_ANNUAL",
                    List.of(
                            createCashFlow(
                                    "2027-01-01", "400",
                                    "0.076086956522",
                                    "0.993324161390",
                                    "397.329664556000"
                            ),
                            createCashFlow(
                                    "2027-07-01", "400",
                                    "0.576086956522",
                                    "0.950549436736",
                                    "380.219774694400"
                            ),
                            createCashFlow(
                                    "2031-01-01", "10400",
                                    "4.076086956522",
                                    "0.698490776548",
                                    "7264.304076099200"
                            )
                    )
            )
    );

    BigDecimal expectedDv01 = response.getDirtyPrice()
            .multiply(response.getModifiedDuration())
            .multiply(new BigDecimal("0.0001"))
            .setScale(6, RoundingMode.HALF_UP);

    assertEquals(0, response.getDv01().compareTo(expectedDv01));
}

@Test
void shouldProduceSameResultsRegardlessOfCashFlowOrder() {

    List<CashFlowRiskInput> originalFlows = List.of(
            createCashFlow(
                    "2027-01-01", "400",
                    "0.076086956522",
                    "0.993324161390",
                    "397.329664556000"
            ),
            createCashFlow(
                    "2027-07-01", "400",
                    "0.576086956522",
                    "0.950549436736",
                    "380.219774694400"
            ),
            createCashFlow(
                    "2031-01-01", "10400",
                    "4.076086956522",
                    "0.698490776548",
                    "7264.304076099200"
            )
    );

    List<CashFlowRiskInput> reversedFlows =
            new ArrayList<>(originalFlows);

    Collections.reverse(reversedFlows);

    RiskAnalysisResponse original = calculator.calculate(
            createRequest(5L, "9.0", "SEMI_ANNUAL", originalFlows));

    RiskAnalysisResponse reversed = calculator.calculate(
            createRequest(5L, "9.0", "SEMI_ANNUAL", reversedFlows));

    assertEquals(0, original.getDirtyPrice()
            .compareTo(reversed.getDirtyPrice()));

    assertEquals(0, original.getMacaulayDuration()
            .compareTo(reversed.getMacaulayDuration()));

    assertEquals(0, original.getModifiedDuration()
            .compareTo(reversed.getModifiedDuration()));

    assertEquals(0, original.getConvexity()
            .compareTo(reversed.getConvexity()));

    assertEquals(0, original.getDv01()
            .compareTo(reversed.getDv01()));
}

@Test
void shouldRejectEmptyCashFlowList() {

    RiskAnalysisRequest request = createRequest(
            5L, "9.0", "SEMI_ANNUAL",
            Collections.emptyList()
    );

    assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculate(request)
    );
}

@Test
void shouldRejectNullRequest() {

    assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculate(null)
    );
}
}

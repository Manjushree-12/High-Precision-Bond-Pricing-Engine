
package com.bondengine.demand.calculator;

import com.bondengine.demand.dto.DemandAnalysisRequest;
import com.bondengine.demand.dto.DemandAnalysisResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DemandCalculatorTest {

    private DemandCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new DemandCalculator();
    }

    private DemandAnalysisRequest createRequest(
            String price, String demand,
            String newPrice, String elasticity) {

        DemandAnalysisRequest request = new DemandAnalysisRequest();

        request.setBasePrice(new BigDecimal(price));
        request.setBaseDemand(new BigDecimal(demand));
        request.setNewPrice(new BigDecimal(newPrice));

        if (elasticity != null) {
            request.setPriceElasticity(new BigDecimal(elasticity));
        }

        return request;
    }

    @Test
    void shouldUseDefaultElasticity() {

        DemandAnalysisResponse response = calculator.calculate(
                createRequest("10000", "1000", "10500", null));

        assertEquals(0, response.getEstimatedDemand()
                .compareTo(new BigDecimal("900.000000")));
    }

    @Test
    void shouldCalculateLowElasticityScenario() {

        DemandAnalysisResponse response = calculator.calculate(
                createRequest("10000", "1000", "10500", "-0.5"));

        assertEquals(0, response.getEstimatedDemand()
                .compareTo(new BigDecimal("975.000000")));
    }

    @Test
    void shouldCalculateHighElasticityScenario() {

        DemandAnalysisResponse response = calculator.calculate(
                createRequest("10000", "1000", "10500", "-3"));

        assertEquals(0, response.getEstimatedDemand()
                .compareTo(new BigDecimal("850.000000")));
    }

    @Test
    void shouldRejectPositiveElasticity() {

        DemandAnalysisRequest request =
                createRequest("10000", "1000", "10500", "2");

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculate(request)
        );
    }

    @Test
    void shouldRejectZeroPrice() {

        DemandAnalysisRequest request =
                createRequest("0", "1000", "10500", "-2");

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculate(request)
        );
    }

    @Test
    void shouldCalculateDemandWhenPriceDecreases() {

        DemandAnalysisResponse response = calculator.calculate(
                createRequest("10000", "1000", "9500", "-2"));

        assertEquals(0, response.getEstimatedDemand()
                .compareTo(new BigDecimal("1100.000000")));
    }

@Test
void shouldKeepDemandUnchangedWhenPriceDoesNotChange() {

    DemandAnalysisResponse response = calculator.calculate(
            createRequest("10000", "1000", "10000", "-2"));

    assertEquals(0, response.getEstimatedDemand()
            .compareTo(new BigDecimal("1000.000000")));
}

@Test
void shouldKeepDemandUnchangedWithZeroElasticity() {

    DemandAnalysisResponse response = calculator.calculate(
            createRequest("10000", "1000", "12000", "0"));

    assertEquals(0, response.getEstimatedDemand()
            .compareTo(new BigDecimal("1000.000000")));
}

@Test
void shouldAcceptMaximumNegativeElasticity() {

    DemandAnalysisResponse response = calculator.calculate(
            createRequest("10000", "1000", "10500", "-10"));

    assertEquals(0, response.getEstimatedDemand()
            .compareTo(new BigDecimal("500.000000")));
}

@Test
void shouldRejectElasticityBelowMinimum() {

    DemandAnalysisRequest request =
            createRequest("10000", "1000", "10500", "-10.1");

    assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculate(request)
    );
}

@Test
void shouldRejectZeroBaseDemand() {

    DemandAnalysisRequest request =
            createRequest("10000", "0", "10500", "-2");

    assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculate(request)
    );
}

@Test
void shouldClampNegativeEstimatedDemandToZero() {

    DemandAnalysisResponse response = calculator.calculate(
            createRequest("10000", "1000", "20000", "-2"));

    assertEquals(0, response.getEstimatedDemand()
            .compareTo(BigDecimal.ZERO));
}
}

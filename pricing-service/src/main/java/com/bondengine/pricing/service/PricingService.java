
package com.bondengine.pricing.service;

import com.bondengine.pricing.client.BondMasterClient;
import com.bondengine.pricing.client.CashFlowClient;
import com.bondengine.pricing.client.MarketDataClient;
import com.bondengine.pricing.calculator.PricingCalculator;
import com.bondengine.pricing.dto.*;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Service
public class PricingService {

    private final BondMasterClient bondMasterClient;
    private final CashFlowClient cashFlowClient;
    private final MarketDataClient marketDataClient;
    private final PricingCalculator pricingCalculator;

    private static final Set<String> SUPPORTED_CONVENTIONS = Set.of(
            "ACT_ACT_ISDA",
            "ACT_ACT_ICMA",
            "ACT_360",
            "ACT_365_FIXED",
            "ACT_365L",
            "THIRTY_360_US",
            "THIRTY_E_360",
            "THIRTY_E_360_ISDA"
    );

    public PricingService(
            BondMasterClient bondMasterClient,
            CashFlowClient cashFlowClient,
            MarketDataClient marketDataClient,
            PricingCalculator pricingCalculator) {

        this.bondMasterClient = bondMasterClient;
        this.cashFlowClient = cashFlowClient;
        this.marketDataClient = marketDataClient;
        this.pricingCalculator = pricingCalculator;
    }

    public PricingResponse calculatePrice(
            Long bondId,
            LocalDate valuationDate,
            LocalDate settlementDate,
            String dayCountConvention) throws Exception {

        // 1. Validate inputs

        if (bondId == null || bondId <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Bond ID must be positive"
            );
        }

        if (valuationDate == null || settlementDate == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Valuation date and settlement date are required"
            );
        }

        if (settlementDate.isBefore(valuationDate)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Settlement date cannot be before valuation date"
            );
        }

        if (dayCountConvention == null ||
                !SUPPORTED_CONVENTIONS.contains(dayCountConvention)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Unsupported day-count convention"
            );
        }

        // 2. Fetch bond details

        BondResponse bond = bondMasterClient.getBond(bondId);

        if (!"ACTIVE".equals(bond.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Bond is not active"
            );
        }

        if (!settlementDate.isBefore(bond.getMaturityDate())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Settlement date must be before bond maturity"
            );
        }

        // 3. Fetch cash flows

        List<CashFlowResponse> cashFlows =
                cashFlowClient.getCashFlows(bondId);

        if (cashFlows == null || cashFlows.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No cash flows found for this bond. Generate its schedule first."
            );
        }

        // 4. Fetch market yield

        MarketQuoteResponse marketQuote =
                marketDataClient.getYield(
                        bond.getIsin(),
                        valuationDate
                );

        if (marketQuote == null || marketQuote.getQuoteValue() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Market yield is unavailable for this bond"
            );
        }

        // 5. Handle zero-coupon bonds

        String effectiveConvention = dayCountConvention;

        if ("ZERO_COUPON".equals(bond.getBondType())
                && "ACT_ACT_ICMA".equals(dayCountConvention)) {

            effectiveConvention = "ACT_ACT_ISDA";
        }

        // 6. Calculate price

        PricingResponse response = pricingCalculator.calculatePrice(
        bond,
        cashFlows,
        marketQuote.getQuoteValue(),
        settlementDate,
        effectiveConvention
);

response.setCouponFrequency(bond.getCouponFrequency());

return response;
    }
}

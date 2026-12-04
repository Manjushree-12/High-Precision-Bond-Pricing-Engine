
package com.bondengine.pricing.controller;

import com.bondengine.pricing.dto.PricingResponse;
import com.bondengine.pricing.service.PricingService;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/pricing")
public class PricingController {

    private final PricingService pricingService;

    public PricingController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @GetMapping("/calculate/{bondId}")
    public PricingResponse calculatePrice(
            @PathVariable Long bondId,
            @RequestParam LocalDate valuationDate,
            @RequestParam LocalDate settlementDate,
            @RequestParam(defaultValue = "ACT_ACT_ICMA")
            String dayCountConvention) throws Exception {

        return pricingService.calculatePrice(
                bondId,
                valuationDate,
                settlementDate,
                dayCountConvention
        );
    }
}

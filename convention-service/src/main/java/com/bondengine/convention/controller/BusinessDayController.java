package com.bondengine.convention.controller;

import com.bondengine.convention.dto.BusinessDayRequest;
import com.bondengine.convention.dto.BusinessDayResponse;
import com.bondengine.convention.service.BusinessDayService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/conventions/business-days")
public class BusinessDayController {

    private final BusinessDayService businessDayService;

    public BusinessDayController(BusinessDayService businessDayService) {
        this.businessDayService = businessDayService;
    }

    @PostMapping("/adjust")
    public BusinessDayResponse adjustDate(
            @Valid @RequestBody BusinessDayRequest request
    ) {
        return businessDayService.adjustDate(request);
    }
}
package com.bondengine.convention.controller;

import com.bondengine.convention.dto.DayCountRequest;
import com.bondengine.convention.dto.DayCountResponse;
import com.bondengine.convention.service.DayCountService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/conventions")
public class DayCountController {

    private final DayCountService dayCountService;

    public DayCountController(DayCountService dayCountService) {
        this.dayCountService = dayCountService;
    }

    @PostMapping("/day-count/calculate")
    public DayCountResponse calculate(
            @Valid @RequestBody DayCountRequest request
    ) {
        return dayCountService.calculate(request);
    }
}
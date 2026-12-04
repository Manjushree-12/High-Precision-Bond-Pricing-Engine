package com.bondengine.convention.service;

import com.bondengine.convention.calculator.DayCountCalculator;
import com.bondengine.convention.dto.DayCountRequest;
import com.bondengine.convention.dto.DayCountResponse;
import org.springframework.stereotype.Service;

@Service
public class DayCountService {

    private final DayCountCalculator calculator;

    public DayCountService(DayCountCalculator calculator) {
        this.calculator = calculator;
    }

    public DayCountResponse calculate(DayCountRequest request) {
        return calculator.calculate(request);
    }
}
package com.bondengine.convention.service;

import com.bondengine.convention.calculator.BusinessDayCalculator;
import com.bondengine.convention.dto.BusinessDayRequest;
import com.bondengine.convention.dto.BusinessDayResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BusinessDayService {

    private final BusinessDayCalculator calculator;

    public BusinessDayService(BusinessDayCalculator calculator) {
        this.calculator = calculator;
    }

    public BusinessDayResponse adjustDate(BusinessDayRequest request) {

        String calendarCode = request.getCalendarCode();

        if (calendarCode == null || calendarCode.isBlank()) {
            calendarCode = "INDIA";
        }

        LocalDate adjustedDate = calculator.adjustDate(
                request.getDate(),
                request.getConvention(),
                calendarCode
        );

        BusinessDayResponse response = new BusinessDayResponse();

        response.setOriginalDate(request.getDate());
        response.setAdjustedDate(adjustedDate);
        response.setBusinessDay(
                calculator.isBusinessDay(request.getDate(), calendarCode)
        );

        return response;
    }
}
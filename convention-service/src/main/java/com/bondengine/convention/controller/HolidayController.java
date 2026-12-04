
package com.bondengine.convention.controller;

import com.bondengine.convention.dto.HolidayRequest;
import com.bondengine.convention.entity.Holiday;
import com.bondengine.convention.service.HolidayService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conventions/holidays")
public class HolidayController {

    private final HolidayService holidayService;

    public HolidayController(HolidayService holidayService) {
        this.holidayService = holidayService;
    }

    @PostMapping
    public Holiday addHoliday(
            @Valid @RequestBody HolidayRequest request
    ) {
        return holidayService.addHoliday(request);
    }

    @GetMapping
    public List<Holiday> getAllHolidays(
            @RequestParam(required = false) String calendarCode
    ) {
        return holidayService.getAllHolidays(calendarCode);
    }

    @GetMapping("/year/{year}")
    public List<Holiday> getHolidaysByYear(
            @RequestParam(defaultValue = "INDIA") String calendarCode,
            @PathVariable int year
    ) {
        return holidayService.getHolidaysByYear(calendarCode, year);
    }

    @DeleteMapping("/{holidayId}")
    public String deleteHoliday(@PathVariable Long holidayId) {
        holidayService.deleteHoliday(holidayId);
        return "Holiday deleted successfully";
    }
}

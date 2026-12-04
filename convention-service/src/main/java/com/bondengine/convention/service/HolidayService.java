package com.bondengine.convention.service;

import com.bondengine.convention.dto.HolidayRequest;
import com.bondengine.convention.entity.Holiday;
import com.bondengine.convention.repository.HolidayRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class HolidayService {

    private final HolidayRepository holidayRepository;

    public HolidayService(HolidayRepository holidayRepository) {
        this.holidayRepository = holidayRepository;
    }

    public Holiday addHoliday(HolidayRequest request) {

        String calendarCode = request.getCalendarCode().trim()
                .toUpperCase();

        if (holidayRepository.existsByHolidayDateAndCalendarCode(
                request.getHolidayDate(), calendarCode)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Holiday already exists for this calendar and date"
            );
        }

        Holiday holiday = new Holiday();
        holiday.setHolidayDate(request.getHolidayDate());
        holiday.setDescription(request.getDescription());
        holiday.setCalendarCode(calendarCode);

        return holidayRepository.save(holiday);
    }

    public List<Holiday> getAllHolidays(String calendarCode) {

        if (calendarCode == null || calendarCode.isBlank()) {
            return holidayRepository.findAll();
        }

        return holidayRepository.findByCalendarCodeAndHolidayDateBetween(
                calendarCode.trim().toUpperCase(),
                LocalDate.of(1900, 1, 1),
                LocalDate.of(2200, 12, 31)
        );
    }

    public List<Holiday> getHolidaysByYear(
            String calendarCode,
            int year
    ) {
        return holidayRepository.findByCalendarCodeAndHolidayDateBetween(
                calendarCode.trim().toUpperCase(),
                LocalDate.of(year, 1, 1),
                LocalDate.of(year, 12, 31)
        );
    }

    public void deleteHoliday(Long holidayId) {

        if (!holidayRepository.existsById(holidayId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Holiday not found"
            );
        }

        holidayRepository.deleteById(holidayId);
    }
}
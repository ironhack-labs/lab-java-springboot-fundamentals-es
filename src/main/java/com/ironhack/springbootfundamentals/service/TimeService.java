package com.ironhack.springbootfundamentals.service;

import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Service
public class TimeService {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    public String getCurrentTime() {
        return LocalTime.now().format(TIME_FORMAT);
    }

    public LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    public DayOfWeek getCurrentDayOfWeek() {
        return LocalDate.now().getDayOfWeek();
    }
}

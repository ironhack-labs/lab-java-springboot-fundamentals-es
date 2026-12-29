package com.ironhack.springbootfundamentals.controller;

import com.ironhack.springbootfundamentals.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class TimeController {

    private final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @GetMapping("/time")
    public String time() {
        return timeService.getCurrentTime();
    }

    @GetMapping("/date")
    public String date() {
        return timeService.getCurrentDate().toString();
    }

    @GetMapping("/day")
    public String day() {
        return timeService.getCurrentDayOfWeek().toString();
    }

    @GetMapping("/all")
    public Map<String, String> all() {
        Map<String, String> info = new LinkedHashMap<>();
        info.put("time", timeService.getCurrentTime());
        info.put("date", timeService.getCurrentDate().toString());
        info.put("day", timeService.getCurrentDayOfWeek().toString());
        return info;
    }
}

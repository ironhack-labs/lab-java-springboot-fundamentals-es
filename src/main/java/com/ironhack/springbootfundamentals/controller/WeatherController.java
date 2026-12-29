package com.ironhack.springbootfundamentals.controller;

import com.ironhack.springbootfundamentals.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/temperature")
    public String temperature() {
        return weatherService.getCurrentTemperature() + " °C";
    }

    @GetMapping("/condition")
    public String condition() {
        return weatherService.getWeatherCondition();
    }

    @GetMapping("/wind")
    public String wind() {
        return weatherService.getWindSpeed() + " km/h";
    }

    @GetMapping("/all")
    public Map<String, Object> all() {
        Map<String, Object> weather = new LinkedHashMap<>();
        weather.put("temperature", weatherService.getCurrentTemperature() + " °C");
        weather.put("condition", weatherService.getWeatherCondition());
        weather.put("windSpeed", weatherService.getWindSpeed() + " km/h");
        return weather;
    }
}

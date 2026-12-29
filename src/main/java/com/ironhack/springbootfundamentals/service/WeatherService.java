package com.ironhack.springbootfundamentals.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class WeatherService {

    private static final List<String> CONDITIONS = List.of("Sunny", "Rainy", "Cloudy", "Windy");

    private final Random random = new Random();

    /** Simulated temperature in Celsius, between -10 and 40 (inclusive). */
    public int getCurrentTemperature() {
        return random.nextInt(-10, 41);
    }

    /** One of "Sunny", "Rainy", "Cloudy" or "Windy". */
    public String getWeatherCondition() {
        return CONDITIONS.get(random.nextInt(CONDITIONS.size()));
    }

    /** Simulated wind speed in km/h, between 0 and 100 (inclusive). */
    public int getWindSpeed() {
        return random.nextInt(0, 101);
    }
}

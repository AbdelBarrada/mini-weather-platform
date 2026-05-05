package com.example.weatherservice.service;

import com.example.weatherservice.model.WeatherDto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Random;

@Service
public class WeatherService {

    private final Random random = new Random();

    @CircuitBreaker(name = "weatherApi", fallbackMethod = "fallbackWeather")
    public WeatherDto getWeatherForCity(Long cityId) {
        // Simule une API externe : température aléatoire
        double temp = -5 + random.nextDouble() * 45; // -5 à 40°C
        String condition = temp > 30 ? "SUNNY" : (temp < 0 ? "SNOW" : "CLOUDY");
        return new WeatherDto(cityId, temp, condition, Instant.now());
    }

    public WeatherDto fallbackWeather(Long cityId, Throwable ex) {
        return new WeatherDto(cityId, 20.0, "UNKNOWN", Instant.now());
    }
}



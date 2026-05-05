package com.example.alertservice.model;

import java.time.Instant;

public record WeatherDto(Long cityId, double temperature, String condition, Instant timestamp) {
}



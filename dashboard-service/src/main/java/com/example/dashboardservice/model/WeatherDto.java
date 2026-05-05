package com.example.dashboardservice.model;

import java.time.Instant;

public record WeatherDto(Long cityId, double temperature, String condition, Instant timestamp) {
}



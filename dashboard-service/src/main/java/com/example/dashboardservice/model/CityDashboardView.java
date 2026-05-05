package com.example.dashboardservice.model;

import java.util.List;

public record CityDashboardView(
        CityDto city,
        WeatherDto currentWeather,
        List<AlertDto> recentAlerts,
        List<AlertDto> history
) {
}



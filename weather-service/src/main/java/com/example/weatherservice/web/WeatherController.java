package com.example.weatherservice.web;

import com.example.weatherservice.model.WeatherDto;
import com.example.weatherservice.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/{cityId}")
    public WeatherDto getWeather(@PathVariable Long cityId) {
        return weatherService.getWeatherForCity(cityId);
    }
}



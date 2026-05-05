package com.example.dashboardservice.client;

import com.example.dashboardservice.model.WeatherDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "weather-service")
public interface WeatherClient {

    @GetMapping("/weather/{cityId}")
    WeatherDto getWeather(@PathVariable("cityId") Long cityId);
}



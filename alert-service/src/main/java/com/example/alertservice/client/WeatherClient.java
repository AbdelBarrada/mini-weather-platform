package com.example.alertservice.client;

import com.example.alertservice.model.WeatherDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "weather-service")
public interface WeatherClient {

    @GetMapping("/weather/{cityId}")
    WeatherDto getWeather(@PathVariable("cityId") Long cityId);
}



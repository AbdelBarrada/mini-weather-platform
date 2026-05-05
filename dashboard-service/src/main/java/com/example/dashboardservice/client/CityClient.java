package com.example.dashboardservice.client;

import com.example.dashboardservice.model.CityDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "city-service")
public interface CityClient {

    @GetMapping("/cities")
    List<CityDto> getCities();
}



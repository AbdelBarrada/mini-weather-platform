package com.example.dashboardservice.client;

import com.example.dashboardservice.model.AlertDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "alert-service")
public interface AlertClient {

    @GetMapping("/alerts")
    List<AlertDto> getAlerts();
}



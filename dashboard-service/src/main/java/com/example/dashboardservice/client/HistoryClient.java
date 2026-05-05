package com.example.dashboardservice.client;

import com.example.dashboardservice.model.AlertDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "history-service")
public interface HistoryClient {

    @GetMapping("/history")
    List<AlertDto> getHistory();

    @GetMapping("/history/city/{cityId}")
    List<AlertDto> getHistoryByCity(@PathVariable("cityId") Long cityId);
}



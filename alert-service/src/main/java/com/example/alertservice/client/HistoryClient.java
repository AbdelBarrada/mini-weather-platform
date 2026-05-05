package com.example.alertservice.client;

import com.example.alertservice.model.AlertDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "history-service")
public interface HistoryClient {

    @PostMapping("/history")
    void save(@RequestBody AlertDto alert);
}



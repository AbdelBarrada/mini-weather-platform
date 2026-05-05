package com.example.alertservice.web;

import com.example.alertservice.model.AlertDto;
import com.example.alertservice.service.AlertGenerator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/alerts")
public class AlertController {

    private final AlertGenerator generator;

    public AlertController(AlertGenerator generator) {
        this.generator = generator;
    }

    @GetMapping
    public List<AlertDto> getAlerts() {
        return generator.getLastAlerts();
    }
}



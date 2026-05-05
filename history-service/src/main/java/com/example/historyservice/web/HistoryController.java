package com.example.historyservice.web;

import com.example.historyservice.model.AlertDto;
import com.example.historyservice.service.HistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/history")
public class HistoryController {

    private final HistoryService service;

    public HistoryController(HistoryService service) {
        this.service = service;
    }

    @PostMapping
    public void save(@RequestBody AlertDto alert) {
        service.save(alert);
    }

    @GetMapping
    public List<AlertDto> all() {
        return service.findAll();
    }

    @GetMapping("/city/{cityId}")
    public List<AlertDto> byCity(@PathVariable Long cityId) {
        return service.findByCity(cityId);
    }
}



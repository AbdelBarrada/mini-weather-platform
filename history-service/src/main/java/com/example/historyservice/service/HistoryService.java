package com.example.historyservice.service;

import com.example.historyservice.model.AlertDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class HistoryService {

    private final List<AlertDto> alerts = new CopyOnWriteArrayList<>();

    public void save(AlertDto alert) {
        alerts.add(alert);
    }

    public List<AlertDto> findAll() {
        return alerts;
    }

    public List<AlertDto> findByCity(Long cityId) {
        return alerts.stream()
                .filter(a -> a.cityId().equals(cityId))
                .toList();
    }
}



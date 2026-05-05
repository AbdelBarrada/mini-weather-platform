package com.example.alertservice.service;

import com.example.alertservice.client.CityClient;
import com.example.alertservice.client.HistoryClient;
import com.example.alertservice.client.WeatherClient;
import com.example.alertservice.model.AlertDto;
import com.example.alertservice.model.CityDto;
import com.example.alertservice.model.WeatherDto;
import org.springframework.stereotype.Service;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class AlertGenerator {

    private final CityClient cityClient;
    private final WeatherClient weatherClient;
    private final HistoryClient historyClient;

    private final List<AlertDto> lastAlerts = new CopyOnWriteArrayList<>();

    public AlertGenerator(CityClient cityClient,
                          WeatherClient weatherClient,
                          HistoryClient historyClient) {
        this.cityClient = cityClient;
        this.weatherClient = weatherClient;
        this.historyClient = historyClient;
    }

    @Scheduled(fixedRate = 300000) // toutes les 5 minutes
    public void checkAlerts() {
        List<CityDto> cities = cityClient.getCities();
        for (CityDto city : cities) {
            WeatherDto weather = weatherClient.getWeather(city.id());
            Optional<AlertDto> alertOpt = evaluate(city, weather);
            alertOpt.ifPresent(alert -> {
                lastAlerts.add(alert);
                historyClient.save(alert);
            });
        }
    }

    private Optional<AlertDto> evaluate(CityDto city, WeatherDto weather) {
        if (weather.temperature() >= 35) {
            return Optional.of(new AlertDto(city.id(), "CANICULE",
                    "Température très élevée dans " + city.name(), Instant.now()));
        }
        if (weather.temperature() <= 0) {
            return Optional.of(new AlertDto(city.id(), "FROID",
                    "Température très basse dans " + city.name(), Instant.now()));
        }
        // Exemple simple : pas d'alerte pour les autres cas
        return Optional.empty();
    }

    public List<AlertDto> getLastAlerts() {
        return lastAlerts;
    }
}



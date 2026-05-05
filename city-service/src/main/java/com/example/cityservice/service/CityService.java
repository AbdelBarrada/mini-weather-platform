package com.example.cityservice.service;

import com.example.cityservice.model.City;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CityService {

    private final Map<Long, City> cities = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    public List<City> findAll() {
        return new ArrayList<>(cities.values());
    }

    public City create(City city) {
        long id = idGen.getAndIncrement();
        City saved = new City(id, city.name(), city.country());
        cities.put(id, saved);
        return saved;
    }

    public City findById(Long id) {
        return cities.get(id);
    }
}



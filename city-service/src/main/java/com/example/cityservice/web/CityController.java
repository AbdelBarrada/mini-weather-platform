package com.example.cityservice.web;

import com.example.cityservice.model.City;
import com.example.cityservice.service.CityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cities")
public class CityController {

    private final CityService service;

    public CityController(CityService service) {
        this.service = service;
    }

    @GetMapping
    public List<City> all() {
        return service.findAll();
    }

    @PostMapping
    public City create(@RequestBody City city) {
        return service.create(city);
    }

    @GetMapping("/{id}")
    public City get(@PathVariable Long id) {
        return service.findById(id);
    }
}



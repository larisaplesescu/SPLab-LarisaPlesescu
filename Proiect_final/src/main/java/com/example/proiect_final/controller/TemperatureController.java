package com.example.proiect_final.controller;

import com.example.proiect_final.model.Temperature;
import com.example.proiect_final.service.TemperatureService;
import org.springframework.web.bind.annotation.*;

@RestController
public class TemperatureController {

    private final TemperatureService service;

    public TemperatureController(TemperatureService service) {
        this.service = service;
    }

    @PostMapping("/temp/update")
    public Temperature updateTemperature(@RequestParam double value) {
        return service.updateTemperature(value);
    }
}

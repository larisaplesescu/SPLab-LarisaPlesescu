package com.example.proiect_final.service;

import com.example.proiect_final.model.Temperature;
import com.example.proiect_final.observer.TemperatureSubject;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class TemperatureGenerator {

    private final TemperatureSubject subject;

    public TemperatureGenerator(TemperatureSubject subject) {
        this.subject = subject;
    }

    @Scheduled(fixedRate = 2000)
    public void generateRandomTemperature() {
        double value = Math.random() * 50; // 0–50°C
        subject.notifyObservers(new Temperature(value));
    }
}

package com.example.proiect_final.service;

import com.example.proiect_final.model.Temperature;
import com.example.proiect_final.observer.AlertObserver;
import com.example.proiect_final.observer.ConsoleObserver;
import com.example.proiect_final.observer.TemperatureSubject;
import org.springframework.stereotype.Service;

@Service
public class TemperatureService {

    private final TemperatureSubject subject;

    public TemperatureService(TemperatureSubject subject,
                              ConsoleObserver consoleObserver,
                              AlertObserver alertObserver) {

        this.subject = subject;

        subject.addObserver(consoleObserver);
        subject.addObserver(alertObserver);
    }

    public Temperature updateTemperature(double value) {
        Temperature t = new Temperature(value);
        subject.notifyObservers(t);
        return t;
    }
}

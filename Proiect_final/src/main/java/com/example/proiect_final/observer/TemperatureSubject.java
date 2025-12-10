package com.example.proiect_final.observer;

import com.example.proiect_final.model.Temperature;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TemperatureSubject implements Subject {

    private final List<TemperatureObserver> observers = new ArrayList<>();
    private Temperature temperature;

    @Override
    public void addObserver(TemperatureObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(TemperatureObserver observer) {
        observers.remove(observer);
    }

    public void setTemperature(Temperature temperature) {
        this.temperature = temperature;
        notifyObservers(temperature);
    }

    @Override
    public void notifyObservers(Temperature temperature) {
        for (TemperatureObserver obs : observers) {
            obs.update(temperature);
        }
    }
}

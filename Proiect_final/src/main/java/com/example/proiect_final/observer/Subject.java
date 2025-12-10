package com.example.proiect_final.observer;

import com.example.proiect_final.model.Temperature;

public interface Subject {
    void addObserver(TemperatureObserver observer);
    void removeObserver(TemperatureObserver observer);
    void notifyObservers(Temperature temperature);
}

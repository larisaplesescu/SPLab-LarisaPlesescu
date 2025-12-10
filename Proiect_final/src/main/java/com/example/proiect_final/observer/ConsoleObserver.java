package com.example.proiect_final.observer;

import com.example.proiect_final.model.Temperature;
import org.springframework.stereotype.Component;

@Component
public class ConsoleObserver implements TemperatureObserver {

    @Override
    public void update(Temperature temperature) {
        System.out.println("[CONSOLE OBSERVER] Temperatura actualizata: " + temperature.getValue());
    }
}

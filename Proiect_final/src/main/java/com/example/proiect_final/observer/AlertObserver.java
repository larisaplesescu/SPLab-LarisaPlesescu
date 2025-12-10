package com.example.proiect_final.observer;

import com.example.proiect_final.model.Temperature;
import org.springframework.stereotype.Component;

@Component
public class AlertObserver implements TemperatureObserver {

    @Override
    public void update(Temperature temperature) {
        if (temperature.getValue() > 38) {
            System.out.println("[ALERT] Temperatura este prea mare! (" + temperature.getValue() + ")");
        }
    }
}

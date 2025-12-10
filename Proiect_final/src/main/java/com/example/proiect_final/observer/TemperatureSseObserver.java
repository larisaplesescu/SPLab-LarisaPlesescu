package com.example.proiect_final.observer;

import com.example.proiect_final.model.Temperature;
import com.example.proiect_final.observer.TemperatureObserver;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;


public class TemperatureSseObserver implements TemperatureObserver {

    private SseEmitter emitter;

    public TemperatureSseObserver(SseEmitter emitter) {
    }

    public void setEmitter(SseEmitter emitter) {
        this.emitter = emitter;
    }

    @Override
    public void update(Temperature temperature) {
        if (emitter != null) {
            try {
                emitter.send(temperature.getValue());
            } catch (Exception e) {
                emitter = null;
            }
        }
    }
}

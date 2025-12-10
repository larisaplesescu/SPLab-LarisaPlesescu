package com.example.proiect_final.controller;

import com.example.proiect_final.model.Temperature;
import com.example.proiect_final.observer.TemperatureSseObserver;
import com.example.proiect_final.observer.TemperatureSubject;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class TemperatureSseController {

    private final TemperatureSubject subject;

    public TemperatureSseController(TemperatureSubject subject) {
        this.subject = subject;
    }

    @GetMapping(value = "/temperature-stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamTemperature() {
        SseEmitter emitter = new SseEmitter();
        TemperatureSseObserver sseObserver = new TemperatureSseObserver(emitter);

        subject.addObserver(sseObserver);

        emitter.onCompletion(() -> subject.removeObserver(sseObserver));
        emitter.onTimeout(() -> subject.removeObserver(sseObserver));

        return emitter;
    }
}

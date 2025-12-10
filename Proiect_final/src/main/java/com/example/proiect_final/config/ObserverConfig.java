package com.example.proiect_final.config;

import com.example.proiect_final.observer.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ObserverConfig {

    @Bean
    public TemperatureSubject temperatureSubject() {
        TemperatureSubject subject = new TemperatureSubject();

        subject.addObserver(new ConsoleObserver());
        subject.addObserver(new AlertObserver());

        return subject;
    }
}

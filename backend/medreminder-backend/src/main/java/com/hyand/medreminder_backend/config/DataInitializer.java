package com.hyand.medreminder_backend.config;

import com.hyand.medreminder_backend.entity.Frequency;
import com.hyand.medreminder_backend.repository.FrequencyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private final FrequencyRepository frequencyRepository;

    public DataInitializer(FrequencyRepository frequencyRepository) {
        this.frequencyRepository = frequencyRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (frequencyRepository.count() == 0) {
            frequencyRepository.save(new Frequency(1L, "Täglich"));
            frequencyRepository.save(new Frequency(2L, "Alle 2 Tage"));
            frequencyRepository.save(new Frequency(3L, "Zweimal pro Monat"));
            frequencyRepository.save(new Frequency(4L, "Nur bei Bedarf"));
            System.out.println("✅ Frequency-Daten initialisiert");
        }
    }
}
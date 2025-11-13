package com.hyand.medreminder_backend.controller;

import com.hyand.medreminder_backend.entity.Frequency;
import com.hyand.medreminder_backend.repository.FrequencyRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/frequency")
public class FrequencyController {

    private final FrequencyRepository frequencyRepository;

    public FrequencyController(FrequencyRepository frequencyRepository) {
        this.frequencyRepository = frequencyRepository;
    }

    @GetMapping("/options")
    public ResponseEntity<List<Frequency>> getFrequencyOptions() {
        List<Frequency> frequencies = frequencyRepository.findAll();
        System.out.println("✅ Frequency options called, found: " + frequencies.size() + " entries");
        return ResponseEntity.ok(frequencies);
    }
}
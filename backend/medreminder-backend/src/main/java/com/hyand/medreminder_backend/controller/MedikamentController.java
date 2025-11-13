package com.hyand.medreminder_backend.controller;

import com.hyand.medreminder_backend.entity.Medikament;
import com.hyand.medreminder_backend.entity.Frequency;
import com.hyand.medreminder_backend.repository.MedikamentRepository;
import com.hyand.medreminder_backend.repository.FrequencyRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/medikamente")
public class MedikamentController {

    private final MedikamentRepository medikamentRepository;
    private final FrequencyRepository frequencyRepository;

    public MedikamentController(MedikamentRepository medikamentRepository, 
                              FrequencyRepository frequencyRepository) {
        this.medikamentRepository = medikamentRepository;
        this.frequencyRepository = frequencyRepository;
    }

    @PostMapping
    public ResponseEntity<?> createMedikament(@RequestBody Medikament medikament) {
        try {
            if (medikament.getFrequency() != null && medikament.getFrequency().getId() != null) {
                Frequency frequency = frequencyRepository.findById(medikament.getFrequency().getId())
                    .orElseThrow(() -> new RuntimeException("Frequency nicht gefunden"));
                medikament.setFrequency(frequency);
            }
            
            Medikament saved = medikamentRepository.save(medikament);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Fehler beim Speichern: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Medikament>> getAllMedikamente() {
        List<Medikament> medikamente = medikamentRepository.findAll();
        return ResponseEntity.ok(medikamente);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medikament> getMedikamentById(@PathVariable Long id) {
        Optional<Medikament> medikament = medikamentRepository.findById(id);
        return medikament.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-frequency/{frequencyId}")
    public ResponseEntity<List<Medikament>> getMedikamenteByFrequency(@PathVariable Long frequencyId) {
        Frequency frequency = frequencyRepository.findById(frequencyId)
            .orElseThrow(() -> new RuntimeException("Frequency nicht gefunden"));
        List<Medikament> medikamente = medikamentRepository.findByFrequency(frequency);
        return ResponseEntity.ok(medikamente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMedikament(@PathVariable Long id, @RequestBody Medikament medikamentDetails) {
        try {
            return medikamentRepository.findById(id)
                .map(existingMedikament -> {
                    if (medikamentDetails.getMedikamentName() != null) {
                        existingMedikament.setMedikamentName(medikamentDetails.getMedikamentName());
                    }
                    if (medikamentDetails.getDosierung() != null) {
                        existingMedikament.setDosierung(medikamentDetails.getDosierung());
                    }
                    if (medikamentDetails.getEingenommen() != null) {
                        existingMedikament.setEingenommen(medikamentDetails.getEingenommen());
                    }
                    if (medikamentDetails.getFrequency() != null && medikamentDetails.getFrequency().getId() != null) {
                        Frequency frequency = frequencyRepository.findById(medikamentDetails.getFrequency().getId())
                            .orElseThrow(() -> new RuntimeException("Frequency nicht gefunden"));
                        existingMedikament.setFrequency(frequency);
                    }

                    Medikament updated = medikamentRepository.save(existingMedikament);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Fehler beim Aktualisieren: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedikament(@PathVariable Long id) {
        if (medikamentRepository.existsById(id)) {
            medikamentRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
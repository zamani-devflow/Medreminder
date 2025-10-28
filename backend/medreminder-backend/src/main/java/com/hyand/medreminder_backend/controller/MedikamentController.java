package com.hyand.medreminder_backend.controller;

import com.hyand.medreminder_backend.entity.Medikament;
import com.hyand.medreminder_backend.repository.MedikamentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/medikamente")
public class MedikamentController {

    private final MedikamentRepository medikamentRepository;

    public MedikamentController(MedikamentRepository medikamentRepository) {
        this.medikamentRepository = medikamentRepository;
    }

    @PostMapping
    public ResponseEntity<Medikament> createMedikament(@RequestBody Medikament medikament) {
        Medikament saved = medikamentRepository.save(medikament);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public Iterable<Medikament> getAll() {
        return medikamentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medikament> getById(@PathVariable Long id) {
        return medikamentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        if (medikamentRepository.existsById(id)) {
            medikamentRepository.deleteById(id);
        }
    }
    @PutMapping("/{id}")
public ResponseEntity<Medikament> updateById(@PathVariable Long id, @RequestBody Medikament medikament) {
    return medikamentRepository.findById(id).map(existing -> {
        if (medikament.getMedikamentName() != null) {
            existing.setMedikamentName(medikament.getMedikamentName());
        }
        if (medikament.getDosierung() != null) {
            existing.setDosierung(medikament.getDosierung());
        }
        if (medikament.getEinnahmezeit() != null) {
            existing.setEinnahmezeit(medikament.getEinnahmezeit());
        }
        if (medikament.getEingenommen() != null) {
            existing.setEingenommen(medikament.getEingenommen());
        }
        // aktualisiertAm wird durch @PreUpdate in der Entity gesetzt, aber zur Sicherheit:
        existing.setAktualisiertAm(java.time.LocalDateTime.now());

        Medikament saved = medikamentRepository.save(existing);
        return ResponseEntity.ok(saved);
    }).orElse(ResponseEntity.notFound().build());
}

}

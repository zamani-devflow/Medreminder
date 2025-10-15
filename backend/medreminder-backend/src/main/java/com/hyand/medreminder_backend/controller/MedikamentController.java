package com.hyand.medreminder_backend.controller;

import com.hyand.medreminder_backend.entity.Medikament;
import com.hyand.medreminder_backend.repository.MedikamentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medikamente")
public class MedikamentController {

    @Autowired
    private MedikamentRepository medikamentRepository;

    @GetMapping
    public List<Medikament> getAllMedikamente() {
        return medikamentRepository.findAll();
    }

    @PostMapping
    public Medikament createMedikament(@RequestBody Medikament medikament) {
        return medikamentRepository.save(medikament);
    }

    @DeleteMapping("/{id}")
    public void deleteMedikament(@PathVariable Long id) {
        medikamentRepository.deleteById(id);
    }
}

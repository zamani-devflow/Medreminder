package com.hyand.medreminder_backend.repository;

import com.hyand.medreminder_backend.entity.Medikament;
import com.hyand.medreminder_backend.entity.Frequency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedikamentRepository extends JpaRepository<Medikament, Long> {
    // ✅ NEU: Medikamente nach Frequency finden
    List<Medikament> findByFrequency(Frequency frequency);
    
    // ✅ NEU: Medikamente nach Name suchen
    List<Medikament> findByMedikamentNameContainingIgnoreCase(String name);
}
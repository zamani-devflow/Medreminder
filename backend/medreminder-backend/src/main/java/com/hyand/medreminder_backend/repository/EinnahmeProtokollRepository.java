package com.hyand.medreminder_backend.repository;

import com.hyand.medreminder_backend.entity.EinnahmeProtokoll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

public interface EinnahmeProtokollRepository extends JpaRepository<EinnahmeProtokoll, Long> {
    List<EinnahmeProtokoll> findByZeitpunktBetweenOrderByZeitpunktDesc(LocalDateTime from, LocalDateTime to);
    List<EinnahmeProtokoll> findByMedikamentIdAndZeitpunktBetweenOrderByZeitpunktDesc(Long medikamentId, LocalDateTime from, LocalDateTime to);
}
    


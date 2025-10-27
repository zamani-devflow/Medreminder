package com.hyand.medreminder_backend.service;

import com.hyand.medreminder_backend.entity.EinnahmeProtokoll;
import com.hyand.medreminder_backend.repository.EinnahmeProtokollRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class EinnahmeProtokollService {

    private final EinnahmeProtokollRepository repo;

    public EinnahmeProtokollService(EinnahmeProtokollRepository repo) {
        this.repo = repo;
    }

    public EinnahmeProtokoll save(EinnahmeProtokoll e) {
        return repo.save(e);
    }

    public List<EinnahmeProtokoll> getForDay(LocalDate day) {
        LocalDateTime from = day.atStartOfDay();
        LocalDateTime to = day.atTime(LocalTime.MAX);
        return repo.findByZeitpunktBetweenOrderByZeitpunktDesc(from, to);
    }

    public List<EinnahmeProtokoll> getForWeek(LocalDate start) {
        LocalDate end = start.plusDays(6);
        LocalDateTime from = start.atStartOfDay();
        LocalDateTime to = end.atTime(LocalTime.MAX);
        return repo.findByZeitpunktBetweenOrderByZeitpunktDesc(from, to);
    }
}

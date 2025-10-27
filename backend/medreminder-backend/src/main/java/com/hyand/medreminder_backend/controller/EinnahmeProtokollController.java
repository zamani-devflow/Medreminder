package com.hyand.medreminder_backend.controller;

import com.hyand.medreminder_backend.entity.EinnahmeProtokoll;
import com.hyand.medreminder_backend.service.EinnahmeProtokollService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/protokoll")
public class EinnahmeProtokollController {

    private final EinnahmeProtokollService service;

    public EinnahmeProtokollController(EinnahmeProtokollService service) {
        this.service = service;
    }

    /**
     * Speichert einen Protokolleintrag.
     * Erwartet ein JSON mit Feldern: medikamentId, medikamentName, zeitpunkt (ISO), status, notiz
     */
    @PostMapping
    public ResponseEntity<EinnahmeProtokoll> save(@RequestBody EinnahmeProtokoll eintrag) {
        EinnahmeProtokoll saved = service.save(eintrag);
        return ResponseEntity.ok(saved);
    }

    /**
     * Liefert alle Einträge für ein bestimmtes Datum (ISO: yyyy-MM-dd).
     * Beispiel: GET /api/protokoll/tag/2025-10-27
     */
    @GetMapping("/tag/{datum}")
    public ResponseEntity<List<EinnahmeProtokoll>> getTag(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate datum) {
        return ResponseEntity.ok(service.getForDay(datum));
    }

    /**
     * Liefert alle Einträge für eine Woche, beginnend mit 'start' (ISO: yyyy-MM-dd).
     * Beispiel: GET /api/protokoll/woche?start=2025-10-21
     */
    @GetMapping("/woche")
    public ResponseEntity<List<EinnahmeProtokoll>> getWoche(
            @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start) {
        return ResponseEntity.ok(service.getForWeek(start));
    }
}

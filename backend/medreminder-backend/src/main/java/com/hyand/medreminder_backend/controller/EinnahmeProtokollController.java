package com.hyand.medreminder_backend.controller;

import com.hyand.medreminder_backend.entity.EinnahmeProtokoll;
import com.hyand.medreminder_backend.entity.Medikament;
import com.hyand.medreminder_backend.service.EinnahmeProtokollService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import com.hyand.medreminder_backend.entity.Status;
import java.util.Locale;


@RestController
@RequestMapping("/api/protokoll")
public class EinnahmeProtokollController {

    private static final Logger log = LoggerFactory.getLogger(EinnahmeProtokollController.class);

    private final EinnahmeProtokollService service;

    public EinnahmeProtokollController(EinnahmeProtokollService service) {
        this.service = service;
    }

    // DTO als statische Klasse mit privaten Feldern und Accessoren
    public static class EinnahmeProtokollDto {
        @NotNull
        private Long medikamentId;
        @NotBlank
        private String medikamentName;
        @NotBlank
        private String zeitpunkt; // ISO String erwartung: yyyy-MM-dd'T'HH:mm:ss
        private String notiz;
        @NotBlank
        private String status;

        public Long getMedikamentId() { return medikamentId; }
        public void setMedikamentId(Long medikamentId) { this.medikamentId = medikamentId; }

        public String getMedikamentName() { return medikamentName; }
        public void setMedikamentName(String medikamentName) { this.medikamentName = medikamentName; }

        public String getZeitpunkt() { return zeitpunkt; }
        public void setZeitpunkt(String zeitpunkt) { this.zeitpunkt = zeitpunkt; }

        public String getNotiz() { return notiz; }
        public void setNotiz(String notiz) { this.notiz = notiz; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    @PostMapping
public ResponseEntity<?> save(@Valid @RequestBody EinnahmeProtokollDto dto) {
    log.debug("POST /api/protokoll dto = {}", dto);

    LocalDateTime zeit;
    try {
        zeit = LocalDateTime.parse(dto.getZeitpunkt());
    } catch (DateTimeParseException e) {
        return ResponseEntity.badRequest().body(Map.of("error","Ungültiges zeitpunkt-Format","detail", e.getMessage()));
    }

    Status statusEnum;
    try {
        statusEnum = Status.valueOf(dto.getStatus().trim().toUpperCase(Locale.ROOT));
    } catch (IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("error","Ungültiger status-Wert","allowed", Status.values()));
    }

    EinnahmeProtokoll e = new EinnahmeProtokoll();
    Medikament medikament = new Medikament();
    medikament.setId(dto.getMedikamentId());
    e.setMedikament(medikament);
    e.setMedikamentName(dto.getMedikamentName());
    e.setNotiz(dto.getNotiz());
    e.setStatus(statusEnum);
    e.setZeitpunkt(zeit);

    EinnahmeProtokoll saved = service.save(e);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}


    @GetMapping("/tag/{datum}")
    public ResponseEntity<List<EinnahmeProtokoll>> getTag(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate datum) {
        return ResponseEntity.ok(service.getForDay(datum));
    }

    @GetMapping("/woche")
    public ResponseEntity<List<EinnahmeProtokoll>> getWoche(
            @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start) {
        return ResponseEntity.ok(service.getForWeek(start));
    }
}

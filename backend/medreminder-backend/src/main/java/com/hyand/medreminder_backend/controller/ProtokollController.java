package com.hyand.medreminder_backend.controller;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.io.IOException;
import com.hyand.medreminder_backend.entity.EinnahmeProtokoll;
import com.hyand.medreminder_backend.repository.EinnahmeProtokollRepository;

@RestController
@RequestMapping("/api")
public class ProtokollController {

    private final EinnahmeProtokollRepository einnahmeProtokollRepository;

    public ProtokollController(EinnahmeProtokollRepository einnahmeProtokollRepository) {
        this.einnahmeProtokollRepository = einnahmeProtokollRepository;
    }

    @GetMapping("/protokoll/export")
    public ResponseEntity<Resource> exportProtokollCsv() throws IOException {
        List<EinnahmeProtokoll> protokolle = einnahmeProtokollRepository.findAll();

        StringBuilder csvBuilder = new StringBuilder();
        csvBuilder.append("ID,Medikament,Status,Zeitpunkt,Notiz,ErstelltAm\n");
        
        for (EinnahmeProtokoll p : protokolle) {
            csvBuilder.append(p.getId()).append(",")
                      .append(escapeCsv(p.getMedikamentName())).append(",")
                      .append(p.getStatus()).append(",")
                      .append(p.getZeitpunkt()).append(",")
                      .append(escapeCsv(p.getNotiz())).append(",")
                      .append(p.getErstelltAm()).append("\n");
        }

        byte[] csvBytes = csvBuilder.toString().getBytes(StandardCharsets.UTF_8);
        ByteArrayResource resource = new ByteArrayResource(csvBytes);

        String filename = "einnahme_protokoll_" + LocalDate.now() + ".csv";

        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
            .contentType(MediaType.parseMediaType("text/csv"))
            .contentLength(csvBytes.length)
            .body(resource);
    }

    private String escapeCsv(String value) {
        if (value == null) return "";
        // Wenn Komma oder Zeilenumbruch, in Anführungszeichen setzen
        if (value.contains(",") || value.contains("\n") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
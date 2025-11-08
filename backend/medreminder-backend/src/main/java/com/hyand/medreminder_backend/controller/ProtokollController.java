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
import com.hyand.medreminder_backend.entity.Protokoll;
import com.hyand.medreminder_backend.repository.ProtokollRepository;

@RestController
@RequestMapping("/api")
public class ProtokollController {

    private final ProtokollRepository protokollRepository;

    public ProtokollController(ProtokollRepository protokollRepository) {
        this.protokollRepository = protokollRepository;
    }

    @GetMapping("/protokoll/export")
    public ResponseEntity<Resource> exportProtokollCsv() throws IOException {
        List<Protokoll> protokolle = protokollRepository.findAll();

        StringBuilder csvBuilder = new StringBuilder();
        csvBuilder.append("ID,Medikament,Eingenommen,Einnahmezeit,ErstelltAm\n");
        for (Protokoll p : protokolle) {
            csvBuilder.append(p.getId()).append(",")
                      .append(p.getMedikament().getMedikamentName()).append(",")
                      .append(p.isEingenommen()).append(",")
                      .append(p.getEinnahmezeit()).append(",")
                      .append(p.getErstelltAm()).append("\n");
        }

        byte[] csvBytes = csvBuilder.toString().getBytes(StandardCharsets.UTF_8);
        ByteArrayResource resource = new ByteArrayResource(csvBytes);

        String filename = "protokoll_" + LocalDate.now() + ".csv";

        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
            .contentType(MediaType.parseMediaType("text/csv"))
            .contentLength(csvBytes.length)
            .body(resource);
    }
}

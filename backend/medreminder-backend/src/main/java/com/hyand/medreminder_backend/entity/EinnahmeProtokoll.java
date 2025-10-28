package com.hyand.medreminder_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.hyand.medreminder_backend.entity.Status;

@Entity
@Table(name = "einnahme_protokoll")
public class EinnahmeProtokoll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "medikament_id")
    private Long medikamentId;

    @Column(name = "medikament_name")
    private String medikamentName;

    @Column(name = "zeitpunkt", nullable = false)
    private LocalDateTime zeitpunkt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;

    @Column(columnDefinition = "TEXT")
    private String notiz;

    @Column(name = "erstellt_am")
    private LocalDateTime erstelltAm;

    @PrePersist
    protected void onCreate() {
        this.erstelltAm = LocalDateTime.now();
    }

    // Getter und Setter

    public Long getId() {
        return id;
    }

    public Long getMedikamentId() {
        return medikamentId;
    }

    public void setMedikamentId(Long medikamentId) {
        this.medikamentId = medikamentId;
    }

    public String getMedikamentName() {
        return medikamentName;
    }

    public void setMedikamentName(String medikamentName) {
        this.medikamentName = medikamentName;
    }

    public LocalDateTime getZeitpunkt() {
        return zeitpunkt;
    }

    public void setZeitpunkt(LocalDateTime zeitpunkt) {
        this.zeitpunkt = zeitpunkt;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getNotiz() {
        return notiz;
    }

    public void setNotiz(String notiz) {
        this.notiz = notiz;
    }

    public LocalDateTime getErstelltAm() {
        return erstelltAm;
    }
}

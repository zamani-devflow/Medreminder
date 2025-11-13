package com.hyand.medreminder_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "einnahme_protokoll")
public class EinnahmeProtokoll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "medikament_id")
    private Medikament medikament;

    @Column(name = "medikament_name")
    private String medikamentName;

    @Column(name = "zeitpunkt", nullable = false)
    private LocalDateTime zeitpunkt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;

    @Column(name = "notiz", columnDefinition = "TEXT")
    private String notiz;

    @Column(name = "erstellt_am")
    private LocalDateTime erstelltAm;

    @PrePersist
    protected void onCreate() {
        this.erstelltAm = LocalDateTime.now();
        if (this.medikamentName == null && this.medikament != null) {
            this.medikamentName = this.medikament.getMedikamentName();
        }
    }

    // Getter und Setter...
    public Long getId() { return id; }
    public Medikament getMedikament() { return medikament; }
    public void setMedikament(Medikament medikament) { 
        this.medikament = medikament;
        if (medikament != null && this.medikamentName == null) {
            this.medikamentName = medikament.getMedikamentName();
        }
    }
    public String getMedikamentName() { return medikamentName; }
    public void setMedikamentName(String medikamentName) { this.medikamentName = medikamentName; }
    public LocalDateTime getZeitpunkt() { return zeitpunkt; }
    public void setZeitpunkt(LocalDateTime zeitpunkt) { this.zeitpunkt = zeitpunkt; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public String getNotiz() { return notiz; }
    public void setNotiz(String notiz) { this.notiz = notiz; }
    public LocalDateTime getErstelltAm() { return erstelltAm; }
    public void setErstelltAm(LocalDateTime erstelltAm) { this.erstelltAm = erstelltAm; }
}
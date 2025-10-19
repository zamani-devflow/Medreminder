package com.hyand.medreminder_backend.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "medikament")
public class Medikament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "medikament_name")
    private String medikamentName;

    @Column(name = "dosierung")
    private String dosierung;

    @Column(name = "einnahmezeit", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime einnahmezeit;

    @Column(name = "eingenommen")
    private Boolean eingenommen;

    @Column(name = "erstellt_am")
    private LocalDateTime erstelltAm;

    @Column(name = "aktualisiert_am")
    private LocalDateTime aktualisiertAm;

    // Automatische Zeitstempel setzen
    @PrePersist
    protected void onCreate() {
        this.erstelltAm = LocalDateTime.now();
        this.aktualisiertAm = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.aktualisiertAm = LocalDateTime.now();
    }

    // Getter und Setter

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedikamentName() {
        return medikamentName;
    }

    public void setMedikamentName(String medikamentName) {
        this.medikamentName = medikamentName;
    }

    public String getDosierung() {
        return dosierung;
    }

    public void setDosierung(String dosierung) {
        this.dosierung = dosierung;
    }

    public LocalDateTime getEinnahmezeit() {
        return einnahmezeit;
    }

    public void setEinnahmezeit(LocalDateTime einnahmezeit) {
        this.einnahmezeit = einnahmezeit;
    }

    public Boolean getEingenommen() {
        return eingenommen;
    }

    public void setEingenommen(Boolean eingenommen) {
        this.eingenommen = eingenommen;
    }

    public LocalDateTime getErstelltAm() {
        return erstelltAm;
    }

    public void setErstelltAm(LocalDateTime erstelltAm) {
        this.erstelltAm = erstelltAm;
    }

    public LocalDateTime getAktualisiertAm() {
        return aktualisiertAm;
    }

    public void setAktualisiertAm(LocalDateTime aktualisiertAm) {
        this.aktualisiertAm = aktualisiertAm;
    }
}

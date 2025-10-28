package com.hyand.medreminder_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Protokoll {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean eingenommen;

    private LocalDateTime einnahmezeit;

    private LocalDateTime erstelltAm;

    @ManyToOne
    @JoinColumn(name = "medikament_id")
    private Medikament medikament;

    // Getter und Setter

    public Long getId() {
        return id;
    }

    public boolean isEingenommen() {
        return eingenommen;
    }

    public void setEingenommen(boolean eingenommen) {
        this.eingenommen = eingenommen;
    }

    public LocalDateTime getEinnahmezeit() {
        return einnahmezeit;
    }

    public void setEinnahmezeit(LocalDateTime einnahmezeit) {
        this.einnahmezeit = einnahmezeit;
    }

    public LocalDateTime getErstelltAm() {
        return erstelltAm;
    }

    public void setErstelltAm(LocalDateTime erstelltAm) {
        this.erstelltAm = erstelltAm;
    }

    public Medikament getMedikament() {
        return medikament;
    }

    public void setMedikament(Medikament medikament) {
        this.medikament = medikament;
    }
    
}

package com.hyand.medreminder_backend.entity;


import jakarta.persistence.*;
import java.time.LocalDateTime;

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

    @Column(name = "status", nullable = false)
    private String status;

    @Column(columnDefinition = "TEXT")
    private String notiz;

    @Column(name = "erstellt_am")
    private LocalDateTime erstelltAm;

    @PrePersist
    protected void onCreate() {
        this.erstelltAm = LocalDateTime.now();
    }
    
}

package com.hyand.medreminder_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "einnahme_zeiten")
public class EinnahmeZeiten {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "uhrzeit", nullable = false)
    private String uhrzeit;
    
    @Column(name = "wochentag")
    private String wochentag = "taeglich";
    
    @ManyToOne
    @JoinColumn(name = "medikament_id", nullable = false)
    private Medikament medikament;

    public EinnahmeZeiten() {}

    public EinnahmeZeiten(String uhrzeit, String wochentag, Medikament medikament) {
        this.uhrzeit = uhrzeit;
        this.wochentag = wochentag;
        this.medikament = medikament;
    }

    // Getter und Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getUhrzeit() { return uhrzeit; }
    public void setUhrzeit(String uhrzeit) { this.uhrzeit = uhrzeit; }
    
    public String getWochentag() { return wochentag; }
    public void setWochentag(String wochentag) { this.wochentag = wochentag; }
    
    public Medikament getMedikament() { return medikament; }
    public void setMedikament(Medikament medikament) { this.medikament = medikament; }
}
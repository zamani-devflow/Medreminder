package com.hyand.medreminder_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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

    @Column(name = "eingenommen")
    private Boolean eingenommen = false;

    @Column(name = "erstellt_am")
    private LocalDateTime erstelltAm;

    @Column(name = "aktualisiert_am")
    private LocalDateTime aktualisiertAm;

    // ✅ NEU: Frequency-Beziehung
    @ManyToOne
    @JoinColumn(name = "frequency_id")
    private Frequency frequency;

    // ✅ Beziehung zu EinnahmeZeiten
    @OneToMany(mappedBy = "medikament", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    private List<EinnahmeZeiten> einnahmeZeiten = new ArrayList<>();

    // ✅ Beziehung zu Protokoll
    @OneToMany(mappedBy = "medikament", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EinnahmeProtokoll> protokolle = new ArrayList<>();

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
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getMedikamentName() { return medikamentName; }
    public void setMedikamentName(String medikamentName) { this.medikamentName = medikamentName; }
    
    public String getDosierung() { return dosierung; }
    public void setDosierung(String dosierung) { this.dosierung = dosierung; }
    
    public Boolean getEingenommen() { return eingenommen; }
    public void setEingenommen(Boolean eingenommen) { this.eingenommen = eingenommen; }
    
    public LocalDateTime getErstelltAm() { return erstelltAm; }
    public void setErstelltAm(LocalDateTime erstelltAm) { this.erstelltAm = erstelltAm; }
    
    public LocalDateTime getAktualisiertAm() { return aktualisiertAm; }
    public void setAktualisiertAm(LocalDateTime aktualisiertAm) { this.aktualisiertAm = aktualisiertAm; }
    
    // ✅ NEU: Frequency Getter/Setter
    public Frequency getFrequency() { return frequency; }
    public void setFrequency(Frequency frequency) { this.frequency = frequency; }
    
    public List<EinnahmeZeiten> getEinnahmeZeiten() { return einnahmeZeiten; }
    public void setEinnahmeZeiten(List<EinnahmeZeiten> einnahmeZeiten) { this.einnahmeZeiten = einnahmeZeiten; }
    
    public List<EinnahmeProtokoll> getProtokolle() { return protokolle; }
    public void setProtokolle(List<EinnahmeProtokoll> protokolle) { this.protokolle = protokolle; }

    // Hilfsmethoden
    public void addEinnahmeZeit(EinnahmeZeiten einnahmeZeit) {
        einnahmeZeiten.add(einnahmeZeit);
        einnahmeZeit.setMedikament(this);
    }

    public void removeEinnahmeZeit(EinnahmeZeiten einnahmeZeit) {
        einnahmeZeiten.remove(einnahmeZeit);
        einnahmeZeit.setMedikament(null);
    }

    public void addProtokoll(EinnahmeProtokoll protokoll) {
        protokolle.add(protokoll);
        protokoll.setMedikament(this);
    }

    public void removeProtokoll(EinnahmeProtokoll protokoll) {
        protokolle.remove(protokoll);
        protokoll.setMedikament(null);
    }

    // ✅ NEU: Hilfsmethode für Frequency-Name
    public String getFrequencyName() {
        return frequency != null ? frequency.getName() : "Nicht gesetzt";
    }

    @Override
    public String toString() {
        return "Medikament{" +
                "id=" + id +
                ", medikamentName='" + medikamentName + '\'' +
                ", dosierung='" + dosierung + '\'' +
                ", frequency=" + (frequency != null ? frequency.getName() : "null") +
                '}';
    }
}
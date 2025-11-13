package com.hyand.medreminder_backend.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "frequency")
public class Frequency {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name", nullable = false, unique = true)
    private String name;
    
    @OneToMany(mappedBy = "frequency")
    private List<Medikament> medikamente = new ArrayList<>();
    
    // Konstruktoren
    public Frequency() {}
    
    public Frequency(String name) {
        this.name = name;
    }
    
    public Frequency(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    
    // Getter und Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public List<Medikament> getMedikamente() { return medikamente; }
    public void setMedikamente(List<Medikament> medikamente) { this.medikamente = medikamente; }

    @Override
    public String toString() {
        return "Frequency{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
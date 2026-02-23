package org.example.competenceservice;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "competence")
public class Competence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nom;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 100)
    private String categorie;

    @Column(name = "niveau_requis", length = 50)
    private String niveauRequis;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public Competence() {}

    // GETTERS & SETTERS
    public Long getId() { return id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public String getNiveauRequis() { return niveauRequis; }
    public void setNiveauRequis(String niveauRequis) { this.niveauRequis = niveauRequis; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}
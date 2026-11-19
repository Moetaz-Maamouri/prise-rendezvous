package tn.medecins.prise_rendezvous.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;


@Entity
@Table(name = "specialite")

public class Specialite {
    @Column (name = "id", nullable = false)
    private Long id;
    @Column (name = "nom", nullable = false)
    private String nom; 
    @Column (name = "description", nullable = true)
    private String description;

    public Specialite() {
        
    }
    public Specialite(Long id, String nom, String description) {
        this.id = id;
        this.nom = nom;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

     @Override
    public String toString() {
        return "Specialite{id=" + id + ", nom='" + nom + "', description='" + description + "'}";
    }

    
}

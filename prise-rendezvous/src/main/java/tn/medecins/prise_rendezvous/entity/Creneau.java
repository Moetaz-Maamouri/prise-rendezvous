package tn.medecins.prise_rendezvous.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "creneau")
public class Creneau {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private LocalDate date;
    @Column(nullable = false)
    private LocalTime dateDebut;
    @Column(nullable = false)
    private LocalTime dateFin;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusCrenau status = StatusCrenau.DISPONIBLE;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medecin_id", nullable = false)
    private Medecin medecin;

    public Creneau() {

    }

    public Creneau(Long id, LocalDate date, LocalTime dateDebut, LocalTime dateFin, StatusCrenau status, Medecin medecin) {
        this.id = id;
        this.date = date;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.status = status;
        this.medecin = medecin;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalTime getHeureDebut() {
        return dateDebut;
    }

    public void setHeureDebut(LocalTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalTime getHeureFin() {
        return dateFin;
    }

    public void setHeureFin(LocalTime dateFin) {
        this.dateFin = dateFin;
    }

    public StatusCrenau getStatus() {
        return status;
    }

    public void setStatus(StatusCrenau status) {
        this.status = status;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Creneau{id=" + id + ", date=" + date + ", " + dateDebut
                + " - " + dateFin + ", statut=" + status + "}";
    }

}

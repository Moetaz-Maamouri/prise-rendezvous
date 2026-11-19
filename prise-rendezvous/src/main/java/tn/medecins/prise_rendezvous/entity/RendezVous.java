package tn.medecins.prise_rendezvous.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "rendez_vous")
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private LocalDateTime dateCreation;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutRendezVous status;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "creneau_id",
            nullable = false,
            unique = true
)
private Creneau creneau;

    public RendezVous() {

    }

    public RendezVous(Long id, LocalDateTime dateCreation, StatutRendezVous status, Creneau creneau) {
        this.id = id;
        this.dateCreation = dateCreation;
        this.status = status;
        this.creneau = creneau;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public StatutRendezVous getStatus() {
        return status;
    }

    public void setStatus(StatutRendezVous status) {
        this.status = status;
    }

    public Creneau getCreneau() {
        return creneau;
    }

    public void setCreneau(Creneau creneau) {
        this.creneau = creneau;
    }

    @Override
    public String toString() {
        return "RendezVous{id=" + id + ", dateCreation=" + dateCreation
                + ", statut=" + status + ", creneau=" + creneau + "}";
    }

}

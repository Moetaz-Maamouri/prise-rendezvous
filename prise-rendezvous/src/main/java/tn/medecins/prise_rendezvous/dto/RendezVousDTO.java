package tn.medecins.prise_rendezvous.dto;

import java.time.LocalDateTime;

import tn.medecins.prise_rendezvous.entity.StatutRendezVous;

public record RendezVousDTO(
        Long id,
        LocalDateTime dateCreation,
        StatutRendezVous statut,
        Long creneauId
) {}

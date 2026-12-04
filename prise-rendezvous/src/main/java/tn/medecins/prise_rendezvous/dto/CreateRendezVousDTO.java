package tn.medecins.prise_rendezvous.dto;

import jakarta.validation.constraints.NotNull;

public record CreateRendezVousDTO(
        @NotNull Long medecinId,
        @NotNull Long creneauId
) {}

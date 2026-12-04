package tn.medecins.prise_rendezvous.dto;

import java.util.List;

public record MedecinDTO(
        Long id,
        String nomComplet,
        String matricule,
        List<String> specialites
) {}

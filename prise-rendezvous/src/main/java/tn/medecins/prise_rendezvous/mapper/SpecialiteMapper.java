package tn.medecins.prise_rendezvous.mapper;

import org.springframework.stereotype.Component;

import tn.medecins.prise_rendezvous.dto.SpecialiteDTO;
import tn.medecins.prise_rendezvous.entity.Specialite;

@Component
public class SpecialiteMapper {
    public SpecialiteDTO toDTO(Specialite specialite) {
        return new SpecialiteDTO(
                specialite.getId(),
                specialite.getNom(),
                specialite.getDescription()
        );
    }
}

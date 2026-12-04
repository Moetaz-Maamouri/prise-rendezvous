package tn.medecins.prise_rendezvous.mapper;

import org.springframework.stereotype.Component;

import tn.medecins.prise_rendezvous.dto.MedecinDTO;
import tn.medecins.prise_rendezvous.entity.Medecin;
import tn.medecins.prise_rendezvous.entity.Specialite;

@Component
public class MedecinMapper {
    public MedecinDTO toDTO(Medecin medecin) {
        return new MedecinDTO(
                medecin.getId(),
                medecin.getPrenom() + " " + medecin.getNom(),
                medecin.getMatricule(),
                medecin.getSpecialites().stream()
                        .map(Specialite::getNom)
                        .toList()
        );
    }
}

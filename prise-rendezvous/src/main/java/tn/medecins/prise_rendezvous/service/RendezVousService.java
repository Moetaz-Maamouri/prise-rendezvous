package tn.medecins.prise_rendezvous.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import tn.medecins.prise_rendezvous.entity.Creneau;
import tn.medecins.prise_rendezvous.entity.Medecin;
import tn.medecins.prise_rendezvous.entity.RendezVous;
import tn.medecins.prise_rendezvous.entity.StatusCrenau;
import tn.medecins.prise_rendezvous.entity.StatutRendezVous;

@Service
public class RendezVousService {

    private final MedecinService medecinService;
    private final List<RendezVous> rendezVous = new ArrayList<>();
    private Long prochainId = 1L;

    public RendezVousService(MedecinService medecinService) {
        this.medecinService = medecinService;
    }

    public synchronized RendezVous addRendezVous(
            Long medecinId, Creneau creneau) {
        Medecin medecin
                = medecinService.findMedecinById(medecinId);
        if (medecin == null) {
            throw new IllegalArgumentException(
                        "Aucun médecin trouvé avec cet identifiant."
            );
        }
        if (creneau.getStatus() != StatusCrenau.DISPONIBLE) {
            throw new IllegalStateException(
                    "Ce créneau n'est pas disponible."
            );
        }
// Réserver le créneau
        creneau.setStatus(StatusCrenau.RESERVE);
// Créer le rendez-vous
        RendezVous rdv = new RendezVous(
                prochainId++,
                LocalDateTime.now(),
                StatutRendezVous.PLANIFIE,
                creneau
        );
// Enregistrer le rendez-vous
        rendezVous.add(rdv);
        return rdv;
    }
}

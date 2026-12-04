package tn.medecins.prise_rendezvous.service;

import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.medecins.prise_rendezvous.entity.Creneau;
import tn.medecins.prise_rendezvous.entity.Medecin;
import tn.medecins.prise_rendezvous.entity.RendezVous;
import tn.medecins.prise_rendezvous.entity.StatusCrenau;
import tn.medecins.prise_rendezvous.entity.StatutRendezVous;
import tn.medecins.prise_rendezvous.exception.ConflictException;
import tn.medecins.prise_rendezvous.exception.ResourceNotFoundException;
import tn.medecins.prise_rendezvous.repository.CreneauRepository;
import tn.medecins.prise_rendezvous.repository.MedecinRepository;
import tn.medecins.prise_rendezvous.repository.RendezVousRepository;

@Service
public class RendezVousService {

    private final MedecinRepository medecinRepository;
    private final CreneauRepository creneauRepository;
    private final RendezVousRepository rendezVousRepository;

    public RendezVousService(
            MedecinRepository medecinRepository,
            CreneauRepository creneauRepository,
            RendezVousRepository rendezVousRepository) {
        this.medecinRepository = medecinRepository;
        this.creneauRepository = creneauRepository;
        this.rendezVousRepository = rendezVousRepository;
    }

    @Transactional
    public synchronized RendezVous create(Long medecinId, Long creneauId) {
        Medecin medecin = medecinRepository.findById(medecinId)
                .orElseThrow(() -> new ResourceNotFoundException("Médecin introuvable."));
        Creneau creneau = creneauRepository.findById(creneauId)
                .orElseThrow(() -> new ResourceNotFoundException("Créneau introuvable."));
        if (!creneau.getMedecin().getId().equals(medecinId)) {
            throw new ConflictException("Ce créneau n'appartient pas au médecin demandé.");
        }
        if (creneau.getStatus() != StatusCrenau.DISPONIBLE) {
            throw new ConflictException("Ce créneau n'est pas disponible.");
        }
        creneau.setStatus(StatusCrenau.RESERVE);
        RendezVous rdv = new RendezVous(
                null,
                LocalDateTime.now(),
                StatutRendezVous.PLANIFIE,
                creneau
        );
        creneauRepository.save(creneau);
        return rendezVousRepository.save(rdv);
    }

    @Deprecated
    public RendezVous addRendezVous(Long medecinId, Creneau creneau) {
        return create(medecinId, creneau.getId());
    }
}

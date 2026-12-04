package tn.medecins.prise_rendezvous.service;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import tn.medecins.prise_rendezvous.entity.Medecin;
import tn.medecins.prise_rendezvous.entity.Specialite;
import tn.medecins.prise_rendezvous.dto.CreateMedecinDTO;
import tn.medecins.prise_rendezvous.dto.MedecinDTO;
import tn.medecins.prise_rendezvous.exception.ConflictException;
import tn.medecins.prise_rendezvous.exception.ResourceNotFoundException;
import tn.medecins.prise_rendezvous.mapper.MedecinMapper;
import tn.medecins.prise_rendezvous.repository.MedecinRepository;
import tn.medecins.prise_rendezvous.repository.SpecialiteRepository;

@Service
public class MedecinService {

    private final MedecinRepository medecinRepository;
    private final SpecialiteRepository specialiteRepository;
    private final MedecinMapper medecinMapper;

    public MedecinService(
            MedecinRepository medecinRepository,
            SpecialiteRepository specialiteRepository,
            MedecinMapper medecinMapper) {
        this.medecinRepository = medecinRepository;
        this.specialiteRepository = specialiteRepository;
        this.medecinMapper = medecinMapper;
    }

    @Transactional
    public Medecin addMedecin(
            String nom,
            String prenom,
            String matricule,
            List<Specialite> specialites) {
        if (nom == null || nom.isBlank()
                || prenom == null || prenom.isBlank()
                || matricule == null || matricule.isBlank()) {
            throw new IllegalArgumentException(
                    "Les informations du médecin sont obligatoires."
            );
        }
        if (specialites == null || specialites.isEmpty()
                || specialites.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("Un médecin doit avoir au moins une spécialité valide."
);
}
if (medecinRepository.existsByMatricule(matricule)) {
            throw new ConflictException(
                    "Ce matricule existe déjà."
            );
        }
        Medecin medecin= new Medecin(nom, prenom, matricule);
        for (Specialite specialite : specialites) {
            medecin.addSpecialite(specialite);
        }
        return medecinRepository.save(medecin);
    }

    @Transactional
    public Medecin findMedecinById(Long id) {
        return medecinRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médecin introuvable."));
    }

    @Transactional(readOnly = true)
    public MedecinDTO findDTOById(Long id) {
        return medecinMapper.toDTO(findMedecinById(id));
    }

    @Transactional(readOnly = true)
    public List<MedecinDTO> getAllDTO(String matricule, String specialite) {
        List<Medecin> medecins;
        if (matricule != null && !matricule.isBlank()) {
            medecins = medecinRepository.findByMatricule(matricule)
                    .map(List::of)
                    .orElseGet(List::of);
        } else if (specialite != null && !specialite.isBlank()) {
            medecins = medecinRepository.findBySpecialiteNom(specialite);
        } else {
            medecins = medecinRepository.findAll();
        }
        return medecins.stream().map(medecinMapper::toDTO).toList();
    }

    @Transactional
    public MedecinDTO create(CreateMedecinDTO dto) {
        List<Specialite> specialites = new ArrayList<>();
        for (Long id : dto.specialiteIds()) {
            Specialite specialite = specialiteRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Spécialité introuvable avec l'identifiant " + id + "."));
            specialites.add(specialite);
        }
        Medecin medecin = addMedecin(
                dto.nom(),
                dto.prenom(),
                dto.matricule(),
                specialites
        );
        return medecinMapper.toDTO(medecin);
    }
}

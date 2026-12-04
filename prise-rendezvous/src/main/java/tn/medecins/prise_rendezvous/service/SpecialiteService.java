package tn.medecins.prise_rendezvous.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.medecins.prise_rendezvous.entity.Specialite;
import tn.medecins.prise_rendezvous.dto.CreateSpecialiteDTO;
import tn.medecins.prise_rendezvous.dto.SpecialiteDTO;
import tn.medecins.prise_rendezvous.dto.UpdateSpecialiteDTO;
import tn.medecins.prise_rendezvous.exception.ConflictException;
import tn.medecins.prise_rendezvous.exception.ResourceNotFoundException;
import tn.medecins.prise_rendezvous.mapper.SpecialiteMapper;
import tn.medecins.prise_rendezvous.repository.MedecinRepository;
import tn.medecins.prise_rendezvous.repository.SpecialiteRepository;

@Service
public class SpecialiteService {
private final SpecialiteRepository specialiteRepository;
private final MedecinRepository medecinRepository;
private final SpecialiteMapper specialiteMapper;
public SpecialiteService(
SpecialiteRepository specialiteRepository,
MedecinRepository medecinRepository,
SpecialiteMapper specialiteMapper) {
this.specialiteRepository = specialiteRepository;
this.medecinRepository = medecinRepository;
this.specialiteMapper = specialiteMapper;
}
@Transactional
public Specialite addSpecialite(
String nom, String description) {
if (nom == null || nom.isBlank()) {
throw new IllegalArgumentException(
"Le nom de la spécialité est obligatoire."
);
}
if (specialiteRepository.existsByNomIgnoreCase(nom)) {
throw new ConflictException(
"Cette spécialité existe déjà."
);
}
Specialite specialite =
new Specialite(nom, description);
return specialiteRepository.save(specialite);
}
public List<Specialite> getAllSpecialites() {
return specialiteRepository.findAll();
}

@Transactional(readOnly = true)
public Specialite findById(Long id) {
    return specialiteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Spécialité introuvable."));
}

@Transactional(readOnly = true)
public List<Specialite> searchByNom(String nom) {
    return specialiteRepository.findByNomIgnoreCase(nom);
}

@Transactional
public SpecialiteDTO create(CreateSpecialiteDTO dto) {
    Specialite specialite = addSpecialite(dto.nom(), dto.description());
    return specialiteMapper.toDTO(specialite);
}

@Transactional(readOnly = true)
public List<SpecialiteDTO> getAllDTO(String nom) {
    List<Specialite> specialites = nom != null && !nom.isBlank()
            ? searchByNom(nom)
            : getAllSpecialites();
    return specialites.stream().map(specialiteMapper::toDTO).toList();
}

@Transactional(readOnly = true)
public SpecialiteDTO findDTOById(Long id) {
    return specialiteMapper.toDTO(findById(id));
}

@Transactional
public SpecialiteDTO update(Long id, UpdateSpecialiteDTO dto) {
    Specialite specialite = findById(id);
    if (!specialite.getNom().equalsIgnoreCase(dto.nom())
            && specialiteRepository.existsByNomIgnoreCase(dto.nom())) {
        throw new ConflictException("Cette spécialité existe déjà.");
    }
    specialite.setNom(dto.nom());
    specialite.setDescription(dto.description());
    return specialiteMapper.toDTO(specialiteRepository.save(specialite));
}

@Transactional
public void delete(Long id) {
    Specialite specialite = findById(id);
    if (medecinRepository.existsBySpecialites_Id(specialite.getId())) {
        throw new ConflictException("Une spécialité associée à un médecin ne peut pas être supprimée.");
    }
    specialiteRepository.delete(specialite);
}
}
package tn.medecins.prise_rendezvous.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import tn.medecins.prise_rendezvous.entity.Specialite;
import tn.medecins.prise_rendezvous.repository.SpecialiteRepository;

@Service
public class SpecialiteService {
private final SpecialiteRepository specialiteRepository;
public SpecialiteService(
SpecialiteRepository specialiteRepository) {
this.specialiteRepository = specialiteRepository;
}
public Specialite addSpecialite(
String nom, String description) {
if (nom == null || nom.isBlank()) {
throw new IllegalArgumentException(
"Le nom de la spécialité est obligatoire."
);
}
if (specialiteRepository
.findByNomIgnoreCase(nom).isPresent()) {
throw new IllegalArgumentException(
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
}
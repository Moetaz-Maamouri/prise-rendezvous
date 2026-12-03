package tn.medecins.prise_rendezvous.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.medecins.prise_rendezvous.entity.Medecin;

public interface MedecinRepository
extends JpaRepository<Medecin, Long> {
Optional<Medecin> findByMatricule(String matricule);
boolean existsByMatricule(String matricule);
}
package tn.medecins.prise_rendezvous.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.medecins.prise_rendezvous.entity.Specialite;

public interface SpecialiteRepository
extends JpaRepository<Specialite, Long> {
Optional<Specialite> findByNomIgnoreCase(String nom);
}
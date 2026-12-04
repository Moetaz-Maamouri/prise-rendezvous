package tn.medecins.prise_rendezvous.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.medecins.prise_rendezvous.entity.Specialite;

public interface SpecialiteRepository
extends JpaRepository<Specialite, Long> {
boolean existsByNomIgnoreCase(String nom);
List<Specialite> findByNomIgnoreCase(String nom);
}
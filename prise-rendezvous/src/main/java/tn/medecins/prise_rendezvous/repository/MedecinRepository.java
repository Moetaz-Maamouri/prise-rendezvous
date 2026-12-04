package tn.medecins.prise_rendezvous.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import tn.medecins.prise_rendezvous.entity.Medecin;

public interface MedecinRepository
extends JpaRepository<Medecin, Long> {
Optional<Medecin> findByMatricule(String matricule);
boolean existsByMatricule(String matricule);
boolean existsBySpecialites_Id(Long specialiteId);

@Query("""
       SELECT DISTINCT m
       FROM Medecin m
       JOIN m.specialites s
       WHERE LOWER(s.nom) = LOWER(:nomSpecialite)
       """)
List<Medecin> findBySpecialiteNom(@Param("nomSpecialite") String nomSpecialite);
}
package tn.medecins.prise_rendezvous.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.medecins.prise_rendezvous.entity.Creneau;
import tn.medecins.prise_rendezvous.entity.StatusCrenau;

public interface CreneauRepository
extends JpaRepository<Creneau, Long> {
List<Creneau> findByMedecinId(Long medecinId);
List<Creneau> findByMedecinIdAndStatus(
    Long medecinId,
    StatusCrenau status
);
}
package tn.esprit.mayssem_sallah_4ssa3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.mayssem_sallah_4ssa3.entité.Contrat;

import java.time.LocalDate;
import java.util.List;

public interface ContratRepository extends JpaRepository<Contrat,Long> {

    List<Contrat> findByValide(Boolean valide);
    List<Contrat> findByDateSignatureBetween(LocalDate dateDebut, LocalDate dateFin);
}

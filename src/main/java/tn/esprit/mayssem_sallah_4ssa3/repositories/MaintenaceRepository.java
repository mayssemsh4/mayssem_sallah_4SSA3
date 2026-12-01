package tn.esprit.mayssem_sallah_4ssa3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.mayssem_sallah_4ssa3.entité.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface MaintenaceRepository extends JpaRepository<Maintenance,Long> {

    List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);
}

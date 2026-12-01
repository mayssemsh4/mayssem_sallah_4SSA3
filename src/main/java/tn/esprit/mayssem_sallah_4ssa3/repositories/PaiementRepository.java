package tn.esprit.mayssem_sallah_4ssa3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.mayssem_sallah_4ssa3.entité.Paiement;

import java.util.List;

public interface PaiementRepository extends JpaRepository<Paiement,Long> {

    List<Paiement> findByCont_IdContrat(Long idContrat);
}

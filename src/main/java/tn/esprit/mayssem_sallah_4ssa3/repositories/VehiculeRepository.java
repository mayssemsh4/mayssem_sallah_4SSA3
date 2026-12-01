package tn.esprit.mayssem_sallah_4ssa3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.mayssem_sallah_4ssa3.entité.vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<vehicule,Long> {


    List<vehicule> findByMarque(String marque);
    List<vehicule> findByCategorie(String categorie);
    List<vehicule> findByStatut(String statut);

    List<vehicule> findByMarqueContaining(String marque);
    List<vehicule> findByModeleStartingWith(String modele);

    List<vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    List<vehicule> findByTarifJournalierLessThan(BigDecimal tarif);
    List<vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    List<vehicule> findByMarqueAndStatut(String marque, String statut);
    List<vehicule> findByCategorieOrCategorie(String categorie1, String categorie2);
    List<vehicule> findByMarqueAndTarifJournalierLessThan(String marque,BigDecimal tarif);

    List<vehicule> findByStatutOrderByTarifJournalierAsc(String statut);
    List<vehicule> findAllByOrderByTarifJournalierDesc();



}

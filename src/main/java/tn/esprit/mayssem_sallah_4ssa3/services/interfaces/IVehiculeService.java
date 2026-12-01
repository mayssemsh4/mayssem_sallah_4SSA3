package tn.esprit.mayssem_sallah_4ssa3.services.interfaces;

import tn.esprit.mayssem_sallah_4ssa3.entité.vehicule;
import tn.esprit.mayssem_sallah_4ssa3.enums.CategorieV;
import tn.esprit.mayssem_sallah_4ssa3.enums.StatutV;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    vehicule ajouterVehicule(vehicule v);
    vehicule updateVehicule(vehicule v);
    void deleteVehicule(Long id);
    vehicule getVehicule(Long id);
    List<vehicule> getAllVehicules();


    List<vehicule> getVehiculesByMarque(String marque);
    List<vehicule> getVehiculesByCategorie(CategorieV categorie);
    List<vehicule> getVehiculesByStatut(StatutV statut);
    List<vehicule> getVehiculesByMarqueContaining(String marque);
    List<vehicule> getVehiculesByModeleStartingWith(String modele);
    List<vehicule> getVehiculesByTarifGreaterThan(BigDecimal tarif);
    List<vehicule> getVehiculesByTarifLessThan(BigDecimal tarif);
    List<vehicule> getVehiculesByTarifGreaterThanEqual(BigDecimal tarif);
    List<vehicule> getVehiculesByMarqueAndStatut(String marque, StatutV statut);
    List<vehicule> getVehiculesByTwoCategories(CategorieV categorie1, CategorieV categorie2);
    List<vehicule> getVehiculesByMarqueAndTarifLessThan(String marque, BigDecimal tarif);
    List<vehicule> getVehiculesByStatutOrderedByTarif(StatutV statut);
    List<vehicule> getAllVehiculesByTarifDesc();
}

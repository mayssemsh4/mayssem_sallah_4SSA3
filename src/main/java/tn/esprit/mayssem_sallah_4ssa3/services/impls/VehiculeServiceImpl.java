package tn.esprit.mayssem_sallah_4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.mayssem_sallah_4ssa3.entité.vehicule;
import tn.esprit.mayssem_sallah_4ssa3.enums.CategorieV;
import tn.esprit.mayssem_sallah_4ssa3.enums.StatutV;
import tn.esprit.mayssem_sallah_4ssa3.repositories.VehiculeRepository;
import tn.esprit.mayssem_sallah_4ssa3.services.interfaces.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@Service
public class VehiculeServiceImpl implements IVehiculeService {

    VehiculeRepository vehiculeRepository;

    @Override
    public vehicule ajouterVehicule(vehicule v) { return vehiculeRepository.save(v); }

    @Override
    public vehicule updateVehicule(vehicule v) { return vehiculeRepository.save(v); }

    @Override
    public void deleteVehicule(Long id) { vehiculeRepository.deleteById(id); }

    @Override
    public vehicule getVehicule(Long id) { return vehiculeRepository.findById(id).get(); }

    @Override
    public List<vehicule> getAllVehicules() { return vehiculeRepository.findAll(); }

    @Override
    public List<vehicule> getVehiculesByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<vehicule> getVehiculesByCategorie(CategorieV categorie) {
        return vehiculeRepository.findByCategorie(categorie.name());
    }

    @Override
    public List<vehicule> getVehiculesByStatut(StatutV statut) {
        return vehiculeRepository.findByStatut(statut.name());
    }

    @Override
    public List<vehicule> getVehiculesByMarqueContaining(String marque) {
        return vehiculeRepository.findByMarqueContaining(marque);
    }

    @Override
    public List<vehicule> getVehiculesByModeleStartingWith(String modele) {
        return vehiculeRepository.findByModeleStartingWith(modele);
    }

    @Override
    public List<vehicule> getVehiculesByTarifGreaterThan(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<vehicule> getVehiculesByTarifLessThan(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    @Override
    public List<vehicule> getVehiculesByTarifGreaterThanEqual(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    @Override
    public List<vehicule> getVehiculesByMarqueAndStatut(String marque, StatutV statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut.name());
    }

    @Override
    public List<vehicule> getVehiculesByTwoCategories(CategorieV categorie1, CategorieV categorie2) {
        return vehiculeRepository.findByCategorieOrCategorie(categorie1.name(), categorie2.name());
    }

    @Override
    public List<vehicule> getVehiculesByMarqueAndTarifLessThan(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    @Override
    public List<vehicule> getVehiculesByStatutOrderedByTarif(StatutV statut) {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(statut.name());
    }

    @Override
    public List<vehicule> getAllVehiculesByTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }
}

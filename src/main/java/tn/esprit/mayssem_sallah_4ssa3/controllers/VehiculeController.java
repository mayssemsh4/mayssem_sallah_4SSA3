package tn.esprit.mayssem_sallah_4ssa3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.mayssem_sallah_4ssa3.entité.vehicule;
import tn.esprit.mayssem_sallah_4ssa3.enums.CategorieV;
import tn.esprit.mayssem_sallah_4ssa3.enums.StatutV;
import tn.esprit.mayssem_sallah_4ssa3.services.interfaces.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/vehicule")
public class VehiculeController {

    IVehiculeService vehiculeService;

    @PostMapping("/ajouter")
    public vehicule ajouterVehicule(@RequestBody vehicule v) { return vehiculeService.ajouterVehicule(v); }

    @PutMapping("/modifier")
    public vehicule updateVehicule(@RequestBody vehicule v) { return vehiculeService.updateVehicule(v); }

    @DeleteMapping("/supprimer/{id}")
    public void deleteVehicule(@PathVariable Long id) { vehiculeService.deleteVehicule(id); }

    @GetMapping("/get/{id}")
    public vehicule getVehicule(@PathVariable Long id) { return vehiculeService.getVehicule(id); }

    @GetMapping("/getAll")
    public List<vehicule> getAllVehicules() { return vehiculeService.getAllVehicules(); }

    @GetMapping("/byMarque/{marque}")
    public List<vehicule> getByMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }

    @GetMapping("/byCategorie/{categorie}")
    public List<vehicule> getByCategorie(@PathVariable CategorieV categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    @GetMapping("/byStatut/{statut}")
    public List<vehicule> getByStatut(@PathVariable StatutV statut) {
        return vehiculeService.getVehiculesByStatut(statut);
    }

    @GetMapping("/byMarqueContaining/{marque}")
    public List<vehicule> getByMarqueContaining(@PathVariable String marque) {
        return vehiculeService.getVehiculesByMarqueContaining(marque);
    }

    @GetMapping("/byModeleStartingWith/{modele}")
    public List<vehicule> getByModeleStartingWith(@PathVariable String modele) {
        return vehiculeService.getVehiculesByModeleStartingWith(modele);
    }

    @GetMapping("/byTarifGreaterThan/{tarif}")
    public List<vehicule> getByTarifGreaterThan(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesByTarifGreaterThan(tarif);
    }

    @GetMapping("/byTarifLessThan/{tarif}")
    public List<vehicule> getByTarifLessThan(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesByTarifLessThan(tarif);
    }

    @GetMapping("/byTarifGreaterThanEqual/{tarif}")
    public List<vehicule> getByTarifGreaterThanEqual(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesByTarifGreaterThanEqual(tarif);
    }

    @GetMapping("/byMarqueAndStatut/{marque}/{statut}")
    public List<vehicule> getByMarqueAndStatut(@PathVariable String marque, @PathVariable StatutV statut) {
        return vehiculeService.getVehiculesByMarqueAndStatut(marque, statut);
    }

    @GetMapping("/byTwoCategories/{categorie1}/{categorie2}")
    public List<vehicule> getByTwoCategories(@PathVariable CategorieV categorie1, @PathVariable CategorieV categorie2) {
        return vehiculeService.getVehiculesByTwoCategories(categorie1, categorie2);
    }

    @GetMapping("/byMarqueAndTarifLessThan/{marque}/{tarif}")
    public List<vehicule> getByMarqueAndTarifLessThan(@PathVariable String marque, @PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesByMarqueAndTarifLessThan(marque, tarif);
    }

    @GetMapping("/byStatutOrderedByTarif/{statut}")
    public List<vehicule> getByStatutOrderedByTarif(@PathVariable StatutV statut) {
        return vehiculeService.getVehiculesByStatutOrderedByTarif(statut);
    }

    @GetMapping("/getAllByTarifDesc")
    public List<vehicule> getAllByTarifDesc() {
        return vehiculeService.getAllVehiculesByTarifDesc();
    }
}

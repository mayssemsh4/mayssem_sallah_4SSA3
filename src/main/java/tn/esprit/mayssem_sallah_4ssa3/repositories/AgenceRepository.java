package tn.esprit.mayssem_sallah_4ssa3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.mayssem_sallah_4ssa3.entité.agence;
import java.util.List;

public interface AgenceRepository extends JpaRepository<agence, Long> {

    List<agence> findByVille(String ville);

    List<agence> findByNomEndingWith(String nom);

}

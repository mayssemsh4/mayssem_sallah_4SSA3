package tn.esprit.mayssem_sallah_4ssa3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.mayssem_sallah_4ssa3.entité.employe;
import tn.esprit.mayssem_sallah_4ssa3.enums.Role;

import java.util.List;

public interface EmployeRepository extends JpaRepository<employe,Long> {

    List<employe> findByA_IdAgence(Long idAgence);
    List<employe> findByRole(Role role);
}

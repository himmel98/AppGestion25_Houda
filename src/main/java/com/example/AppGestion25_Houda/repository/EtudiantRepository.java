package com.example.AppGestion25_Houda.repository;

import com.example.AppGestion25_Houda.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    List<Etudiant> findByNomContainingIgnoreCase(String keyword);
    List<Etudiant> findByFormation_Id(Long formationId);
    boolean existsByEmail(String email);
}

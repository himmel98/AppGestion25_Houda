package com.example.AppGestion25_Houda.repository;

import com.example.AppGestion25_Houda.entity.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormationRepository extends JpaRepository<Formation, Long> {
    List<Formation> findByTitreContainingIgnoreCase(String keyword);
}

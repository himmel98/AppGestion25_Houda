package com.example.AppGestion25_Houda.service;

import com.example.AppGestion25_Houda.entity.Etudiant;
import com.example.AppGestion25_Houda.entity.Formation;
import com.example.AppGestion25_Houda.repository.EtudiantRepository;
import com.example.AppGestion25_Houda.repository.FormationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {

    private final EtudiantRepository repo;
    private final FormationRepository formationRepo;

    public EtudiantService(EtudiantRepository repo, FormationRepository formationRepo) {
        this.repo = repo;
        this.formationRepo = formationRepo;
    }

    /** Lister tous les étudiants, ou seulement ceux d'une formation donnée */
    public List<Etudiant> all(Long formationId) {
        if (formationId != null) {
            return repo.findByFormation_Id(formationId);
        }
        return repo.findAll();
    }

    public Etudiant get(Long id) {
        return repo.findById(id).orElseThrow();
    }

    /** Créer un étudiant (optionnellement rattaché à une formation) */
    public Etudiant save(Etudiant e, Long formationId) {
        if (repo.existsByEmail(e.getEmail())) {
            throw new IllegalArgumentException("Email déjà utilisé !");
        }
        if (formationId != null) {
            Formation f = formationRepo.findById(formationId).orElseThrow();
            e.setFormation(f);
        } else {
            e.setFormation(null);
        }
        return repo.save(e);
    }

    /** Modifier un étudiant (et éventuellement changer sa formation) */
    public Etudiant update(Long id, Etudiant e, Long formationId) {
        Etudiant db = get(id);
        db.setNom(e.getNom());
        db.setEmail(e.getEmail());

        if (formationId != null) {
            Formation f = formationRepo.findById(formationId).orElseThrow();
            db.setFormation(f);
        } else {
            db.setFormation(null);
        }
        return repo.save(db);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

package com.example.AppGestion25_Houda.service;

import com.example.AppGestion25_Houda.entity.Formation;
import com.example.AppGestion25_Houda.repository.FormationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FormationService {

    private final FormationRepository repo;

    public FormationService(FormationRepository repo) {
        this.repo = repo;
    }

    public List<Formation> all() {
        return repo.findAll();
    }

    public Formation get(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Formation save(Formation f) {
        return repo.save(f);
    }

    public Formation update(Long id, Formation f) {
        Formation db = get(id);
        db.setTitre(f.getTitre());
        db.setNb(f.getNb());
        return repo.save(db);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

package com.example.AppGestion25_Houda.controller;

import com.example.AppGestion25_Houda.entity.Formation;
import com.example.AppGestion25_Houda.service.FormationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/formations")
@CrossOrigin // permet d’appeler depuis Angular/React si besoin
public class FormationController {

    private final FormationService service;

    public FormationController(FormationService service) {
        this.service = service;
    }

    // GET /api/formations
    @GetMapping
    public List<Formation> list() {
        return service.all();
    }

    // GET /api/formations/{id}
    @GetMapping("/{id}")
    public Formation get(@PathVariable Long id) {
        return service.get(id);
    }

    // POST /api/formations
    @PostMapping
    public ResponseEntity<Formation> create(@RequestBody Formation f) {
        Formation saved = service.save(f);
        return ResponseEntity
                .created(URI.create("/api/formations/" + saved.getId()))
                .body(saved);
    }

    // PUT /api/formations/{id}
    @PutMapping("/{id}")
    public Formation update(@PathVariable Long id, @RequestBody Formation f) {
        return service.update(id, f);
    }

    // DELETE /api/formations/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

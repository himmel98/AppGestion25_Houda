package com.example.AppGestion25_Houda.controller;

import com.example.AppGestion25_Houda.entity.Etudiant;
import com.example.AppGestion25_Houda.service.EtudiantService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/etudiants")
@CrossOrigin
public class EtudiantController {

    private final EtudiantService service;

    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    // GET /api/etudiants  ?formationId=1
    @GetMapping
    public List<Etudiant> list(@RequestParam(required = false) Long formationId) {
        return service.all(formationId);
    }

    // GET /api/etudiants/{id}
    @GetMapping("/{id}")
    public Etudiant get(@PathVariable Long id) {
        return service.get(id);
    }

    // POST /api/etudiants  (option: ?formationId=1)
    @PostMapping
    public ResponseEntity<Etudiant> save(@Valid @RequestBody Etudiant e,
                                         @RequestParam(required = false) Long formationId) {
        Etudiant saved = service.save(e, formationId);
        return ResponseEntity
                .created(URI.create("/api/etudiants/" + saved.getCode()))
                .body(saved);
    }

    // PUT /api/etudiants/{id}
    @PutMapping("/{id}")
    public Etudiant update(@PathVariable Long id,
                           @Valid @RequestBody Etudiant e,
                           @RequestParam(required = false) Long formationId) {
        return service.update(id, e, formationId);
    }

    // DELETE /api/etudiants/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

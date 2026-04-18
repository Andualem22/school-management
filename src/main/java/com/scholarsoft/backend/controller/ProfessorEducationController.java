package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.ProfessorEducation;
import com.scholarsoft.backend.service.ProfessorEducationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/professor-education")
@CrossOrigin(origins = "*")
public class ProfessorEducationController {

    private final ProfessorEducationService professorEducationService;

    public ProfessorEducationController(ProfessorEducationService professorEducationService) {
        this.professorEducationService = professorEducationService;
    }

    @GetMapping
    public List<ProfessorEducation> getAll() {
        return professorEducationService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorEducation> getById(@PathVariable UUID id) {
        return professorEducationService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProfessorEducation create(@RequestBody ProfessorEducation entity) {
        return professorEducationService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfessorEducation> update(@PathVariable UUID id, @RequestBody ProfessorEducation entity) {
        try {
            return ResponseEntity.ok(professorEducationService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        professorEducationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByProfessor/{professorId}")
    public List<ProfessorEducation> findByProfessorId(@PathVariable UUID professorId) {
        return professorEducationService.findByProfessorId(professorId);
    }
}

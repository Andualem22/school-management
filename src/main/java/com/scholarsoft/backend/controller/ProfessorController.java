package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.Professor;
import com.scholarsoft.backend.service.ProfessorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/professors")
@CrossOrigin(origins = "*")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @GetMapping
    public List<Professor> getAll() {
        return professorService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Professor> getById(@PathVariable java.util.UUID id) {
        return professorService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Professor create(@RequestBody Professor entity) {
        return professorService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Professor> update(@PathVariable java.util.UUID id, @RequestBody Professor entity) {
        try {
            return ResponseEntity.ok(professorService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable java.util.UUID id) {
        professorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByDepartment/{departmentId}")
    public java.util.List<Professor> findByDepartmentId(@PathVariable java.util.UUID departmentId) {
        return professorService.findByDepartmentId(departmentId);
    }
}

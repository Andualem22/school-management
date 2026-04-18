package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.ResearchProject;
import com.scholarsoft.backend.service.ResearchProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/research-projects")
@CrossOrigin(origins = "*")
public class ResearchProjectController {

    private final ResearchProjectService researchProjectService;

    public ResearchProjectController(ResearchProjectService researchProjectService) {
        this.researchProjectService = researchProjectService;
    }

    @GetMapping
    public List<ResearchProject> getAll() {
        return researchProjectService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResearchProject> getById(@PathVariable UUID id) {
        return researchProjectService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResearchProject create(@RequestBody ResearchProject entity) {
        return researchProjectService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResearchProject> update(@PathVariable UUID id, @RequestBody ResearchProject entity) {
        try {
            return ResponseEntity.ok(researchProjectService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        researchProjectService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByProfessor/{professorId}")
    public List<ResearchProject> findByProfessorId(@PathVariable UUID professorId) {
        return researchProjectService.findByProfessorId(professorId);
    }
}

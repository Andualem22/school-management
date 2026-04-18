package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.Publication;
import com.scholarsoft.backend.service.PublicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/publications")
@CrossOrigin(origins = "*")
public class PublicationController {

    private final PublicationService publicationService;

    public PublicationController(PublicationService publicationService) {
        this.publicationService = publicationService;
    }

    @GetMapping
    public List<Publication> getAll() {
        return publicationService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Publication> getById(@PathVariable UUID id) {
        return publicationService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Publication create(@RequestBody Publication entity) {
        return publicationService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Publication> update(@PathVariable UUID id, @RequestBody Publication entity) {
        try {
            return ResponseEntity.ok(publicationService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        publicationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByProfessor/{professorId}")
    public List<Publication> findByProfessorId(@PathVariable UUID professorId) {
        return publicationService.findByProfessorId(professorId);
    }
}

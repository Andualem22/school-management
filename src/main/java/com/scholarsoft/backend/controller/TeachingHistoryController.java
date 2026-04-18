package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.TeachingHistory;
import com.scholarsoft.backend.service.TeachingHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/teaching-history")
@CrossOrigin(origins = "*")
public class TeachingHistoryController {

    private final TeachingHistoryService teachingHistoryService;

    public TeachingHistoryController(TeachingHistoryService teachingHistoryService) {
        this.teachingHistoryService = teachingHistoryService;
    }

    @GetMapping
    public List<TeachingHistory> getAll() {
        return teachingHistoryService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeachingHistory> getById(@PathVariable UUID id) {
        return teachingHistoryService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public TeachingHistory create(@RequestBody TeachingHistory entity) {
        return teachingHistoryService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeachingHistory> update(@PathVariable UUID id, @RequestBody TeachingHistory entity) {
        try {
            return ResponseEntity.ok(teachingHistoryService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        teachingHistoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByProfessor/{professorId}")
    public List<TeachingHistory> findByProfessorId(@PathVariable UUID professorId) {
        return teachingHistoryService.findByProfessorId(professorId);
    }
}

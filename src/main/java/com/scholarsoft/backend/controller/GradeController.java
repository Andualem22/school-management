package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.Grade;
import com.scholarsoft.backend.service.GradeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/grades")
@CrossOrigin(origins = "*")
public class GradeController {

    private final GradeService gradeService;

    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    @GetMapping
    public List<Grade> getAll() {
        return gradeService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Grade> getById(@PathVariable java.util.UUID id) {
        return gradeService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Grade create(@RequestBody Grade entity) {
        return gradeService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grade> update(@PathVariable java.util.UUID id, @RequestBody Grade entity) {
        try {
            return ResponseEntity.ok(gradeService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable java.util.UUID id) {
        gradeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByStudent/{studentId}")
    public java.util.List<Grade> findByStudentId(@PathVariable java.util.UUID studentId) {
        return gradeService.findByStudentId(studentId);
    }
}

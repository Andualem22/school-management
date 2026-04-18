package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.CourseMaterial;
import com.scholarsoft.backend.service.CourseMaterialService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/course-materials")
@CrossOrigin(origins = "*")
public class CourseMaterialController {

    private final CourseMaterialService courseMaterialService;

    public CourseMaterialController(CourseMaterialService courseMaterialService) {
        this.courseMaterialService = courseMaterialService;
    }

    @GetMapping
    public List<CourseMaterial> getAll() {
        return courseMaterialService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseMaterial> getById(@PathVariable UUID id) {
        return courseMaterialService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public CourseMaterial create(@RequestBody CourseMaterial entity) {
        return courseMaterialService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseMaterial> update(@PathVariable UUID id, @RequestBody CourseMaterial entity) {
        try {
            return ResponseEntity.ok(courseMaterialService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        courseMaterialService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByCourse/{courseId}")
    public List<CourseMaterial> findByCourseId(@PathVariable UUID courseId) {
        return courseMaterialService.findByCourseId(courseId);
    }
}

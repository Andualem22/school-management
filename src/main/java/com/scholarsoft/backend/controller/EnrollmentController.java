package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.Enrollment;
import com.scholarsoft.backend.service.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/enrollments")
@CrossOrigin(origins = "*")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public List<Enrollment> getAll() {
        return enrollmentService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enrollment> getById(@PathVariable UUID id) {
        return enrollmentService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Enrollment create(@RequestBody Enrollment entity) {
        return enrollmentService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enrollment> update(@PathVariable UUID id, @RequestBody Enrollment entity) {
        try {
            return ResponseEntity.ok(enrollmentService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        enrollmentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByStudent/{studentId}")
    public List<Enrollment> findByStudentId(@PathVariable UUID studentId) {
        return enrollmentService.findByStudentId(studentId);
    }

    @GetMapping("/getByCourse/{courseId}")
    public List<Enrollment> findByCourseId(@PathVariable UUID courseId) {
        return enrollmentService.findByCourseId(courseId);
    }
}

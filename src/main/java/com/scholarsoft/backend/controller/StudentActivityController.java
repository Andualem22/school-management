package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.StudentActivity;
import com.scholarsoft.backend.service.StudentActivityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/student-activities")
@CrossOrigin(origins = "*")
public class StudentActivityController {

    private final StudentActivityService studentActivityService;

    public StudentActivityController(StudentActivityService studentActivityService) {
        this.studentActivityService = studentActivityService;
    }

    @GetMapping
    public List<StudentActivity> getAll() {
        return studentActivityService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentActivity> getById(@PathVariable UUID id) {
        return studentActivityService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public StudentActivity create(@RequestBody StudentActivity entity) {
        return studentActivityService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentActivity> update(@PathVariable UUID id, @RequestBody StudentActivity entity) {
        try {
            return ResponseEntity.ok(studentActivityService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        studentActivityService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByStudent/{studentId}")
    public List<StudentActivity> findByStudentId(@PathVariable UUID studentId) {
        return studentActivityService.findByStudentId(studentId);
    }
}

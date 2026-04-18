package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.Course;
import com.scholarsoft.backend.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/courses")
@CrossOrigin(origins = "*")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getAll() {
        return courseService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable UUID id) {
        return courseService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Course create(@RequestBody Course entity) {
        return courseService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(@PathVariable UUID id, @RequestBody Course entity) {
        try {
            return ResponseEntity.ok(courseService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByDepartment/{departmentId}")
    public List<Course> findByDepartmentEntityId(@PathVariable UUID departmentId) {
        return courseService.findByDepartmentEntityId(departmentId);
    }

    @GetMapping("/getByProfessor/{professorId}")
    public List<Course> findByProfessorEntityId(@PathVariable UUID professorId) {
        return courseService.findByProfessorEntityId(professorId);
    }
}

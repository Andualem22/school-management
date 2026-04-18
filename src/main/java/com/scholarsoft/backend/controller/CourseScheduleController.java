package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.CourseSchedule;
import com.scholarsoft.backend.service.CourseScheduleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/course-schedules")
@CrossOrigin(origins = "*")
public class CourseScheduleController {

    private final CourseScheduleService courseScheduleService;

    public CourseScheduleController(CourseScheduleService courseScheduleService) {
        this.courseScheduleService = courseScheduleService;
    }

    @GetMapping
    public List<CourseSchedule> getAll() {
        return courseScheduleService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseSchedule> getById(@PathVariable UUID id) {
        return courseScheduleService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public CourseSchedule create(@RequestBody CourseSchedule entity) {
        return courseScheduleService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseSchedule> update(@PathVariable UUID id, @RequestBody CourseSchedule entity) {
        try {
            return ResponseEntity.ok(courseScheduleService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        courseScheduleService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByCourse/{courseId}")
    public List<CourseSchedule> findByCourseId(@PathVariable UUID courseId) {
        return courseScheduleService.findByCourseId(courseId);
    }
}

package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Course;
import com.scholarsoft.backend.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAll() {
        return courseRepository.findAll();
    }

    public Optional<Course> getById(java.util.UUID id) {
        return courseRepository.findById(id);
    }

    public Course create(Course entity) {
        return courseRepository.save(entity);
    }

    public Course update(java.util.UUID id, Course entity) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found for id: " + id);
        }
        entity.setId(id);
        return courseRepository.save(entity);
    }

    public void delete(java.util.UUID id) {
        courseRepository.deleteById(id);
    }

    public java.util.List<Course> findByDepartmentEntityId(java.util.UUID departmentId) {
        return courseRepository.findByDepartmentEntityId(departmentId);
    }

    public java.util.List<Course> findByProfessorEntityId(java.util.UUID professorId) {
        return courseRepository.findByProfessorEntityId(professorId);
    }
}

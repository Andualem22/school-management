package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Enrollment;
import com.scholarsoft.backend.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<Enrollment> getAll() {
        return enrollmentRepository.findAll();
    }

    public java.util.Optional<Enrollment> getById(java.util.UUID id) {
        return enrollmentRepository.findById(id);
    }

    public Enrollment create(Enrollment entity) {
        return enrollmentRepository.save(entity);
    }

    public Enrollment update(java.util.UUID id, Enrollment entity) {
        if (!enrollmentRepository.existsById(id)) {
            throw new RuntimeException("Enrollment not found for id: " + id);
        }
        return enrollmentRepository.save(entity);
    }

    public void delete(java.util.UUID id) {
        enrollmentRepository.deleteById(id);
    }

    public java.util.List<Enrollment> findByStudentId(java.util.UUID studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public java.util.List<Enrollment> findByCourseId(java.util.UUID courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }
}

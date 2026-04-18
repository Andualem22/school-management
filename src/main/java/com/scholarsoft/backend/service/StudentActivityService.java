package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.StudentActivity;
import com.scholarsoft.backend.repository.StudentActivityRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class StudentActivityService {

    private final StudentActivityRepository studentActivityRepository;

    public StudentActivityService(StudentActivityRepository studentActivityRepository) {
        this.studentActivityRepository = studentActivityRepository;
    }

    public List<StudentActivity> getAll() {
        return studentActivityRepository.findAll();
    }

    public Optional<StudentActivity> getById(UUID id) {
        return studentActivityRepository.findById(id);
    }

    public StudentActivity create(StudentActivity entity) {
        return studentActivityRepository.save(entity);
    }

    public StudentActivity update(UUID id, StudentActivity entity) {
        if (!studentActivityRepository.existsById(id)) {
            throw new RuntimeException("StudentActivity not found for id: " + id);
        }
        entity.setId(id);
        return studentActivityRepository.save(entity);
    }

    public void delete(UUID id) {
        studentActivityRepository.deleteById(id);
    }

    public java.util.List<StudentActivity> findByStudentId(UUID studentId) {
        return studentActivityRepository.findByStudentId(studentId);
    }
}

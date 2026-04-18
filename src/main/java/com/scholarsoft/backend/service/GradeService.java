package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Grade;
import com.scholarsoft.backend.repository.GradeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GradeService {

    private final GradeRepository gradeRepository;

    public GradeService(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    public List<Grade> getAll() {
        return gradeRepository.findAll();
    }

    public java.util.Optional<Grade> getById(java.util.UUID id) {
        return gradeRepository.findById(id);
    }

    public Grade create(Grade entity) {
        return gradeRepository.save(entity);
    }

    public Grade update(java.util.UUID id, Grade entity) {
        if (!gradeRepository.existsById(id)) {
            throw new RuntimeException("Grade not found for id: " + id);
        }
        return gradeRepository.save(entity);
    }

    public void delete(java.util.UUID id) {
        gradeRepository.deleteById(id);
    }

    public java.util.List<Grade> findByStudentId(java.util.UUID studentId) {
        return gradeRepository.findByStudentId(studentId);
    }
}

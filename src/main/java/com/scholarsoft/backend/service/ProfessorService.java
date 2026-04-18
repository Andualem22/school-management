package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Professor;
import com.scholarsoft.backend.repository.ProfessorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    public ProfessorService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    public List<Professor> getAll() {
        return professorRepository.findAll();
    }

    public java.util.Optional<Professor> getById(java.util.UUID id) {
        return professorRepository.findById(id);
    }

    public Professor create(Professor entity) {
        return professorRepository.save(entity);
    }

    public Professor update(java.util.UUID id, Professor entity) {
        if (!professorRepository.existsById(id)) {
            throw new RuntimeException("Professor not found for id: " + id);
        }
        return professorRepository.save(entity);
    }

    public void delete(java.util.UUID id) {
        professorRepository.deleteById(id);
    }

    public java.util.List<Professor> findByDepartmentId(java.util.UUID departmentId) {
        return professorRepository.findByDepartmentId(departmentId);
    }
}

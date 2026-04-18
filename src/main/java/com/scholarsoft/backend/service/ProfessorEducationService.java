package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.ProfessorEducation;
import com.scholarsoft.backend.repository.ProfessorEducationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProfessorEducationService {

    private final ProfessorEducationRepository professorEducationRepository;

    public ProfessorEducationService(ProfessorEducationRepository professorEducationRepository) {
        this.professorEducationRepository = professorEducationRepository;
    }

    public List<ProfessorEducation> getAll() {
        return professorEducationRepository.findAll();
    }

    public Optional<ProfessorEducation> getById(UUID id) {
        return professorEducationRepository.findById(id);
    }

    public ProfessorEducation create(ProfessorEducation entity) {
        return professorEducationRepository.save(entity);
    }

    public ProfessorEducation update(UUID id, ProfessorEducation entity) {
        if (!professorEducationRepository.existsById(id)) {
            throw new RuntimeException("ProfessorEducation not found for id: " + id);
        }
        entity.setId(id);
        return professorEducationRepository.save(entity);
    }

    public void delete(UUID id) {
        professorEducationRepository.deleteById(id);
    }

    public java.util.List<ProfessorEducation> findByProfessorId(UUID professorId) {
        return professorEducationRepository.findByProfessorId(professorId);
    }
}

package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.ResearchProject;
import com.scholarsoft.backend.repository.ResearchProjectRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ResearchProjectService {

    private final ResearchProjectRepository researchProjectRepository;

    public ResearchProjectService(ResearchProjectRepository researchProjectRepository) {
        this.researchProjectRepository = researchProjectRepository;
    }

    public List<ResearchProject> getAll() {
        return researchProjectRepository.findAll();
    }

    public Optional<ResearchProject> getById(UUID id) {
        return researchProjectRepository.findById(id);
    }

    public ResearchProject create(ResearchProject entity) {
        return researchProjectRepository.save(entity);
    }

    public ResearchProject update(UUID id, ResearchProject entity) {
        if (!researchProjectRepository.existsById(id)) {
            throw new RuntimeException("ResearchProject not found for id: " + id);
        }
        entity.setId(id);
        return researchProjectRepository.save(entity);
    }

    public void delete(UUID id) {
        researchProjectRepository.deleteById(id);
    }

    public java.util.List<ResearchProject> findByProfessorId(UUID professorId) {
        return researchProjectRepository.findByProfessorId(professorId);
    }
}

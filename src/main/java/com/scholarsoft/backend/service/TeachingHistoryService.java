package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.TeachingHistory;
import com.scholarsoft.backend.repository.TeachingHistoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TeachingHistoryService {

    private final TeachingHistoryRepository teachingHistoryRepository;

    public TeachingHistoryService(TeachingHistoryRepository teachingHistoryRepository) {
        this.teachingHistoryRepository = teachingHistoryRepository;
    }

    public List<TeachingHistory> getAll() {
        return teachingHistoryRepository.findAll();
    }

    public Optional<TeachingHistory> getById(UUID id) {
        return teachingHistoryRepository.findById(id);
    }

    public TeachingHistory create(TeachingHistory entity) {
        return teachingHistoryRepository.save(entity);
    }

    public TeachingHistory update(UUID id, TeachingHistory entity) {
        if (!teachingHistoryRepository.existsById(id)) {
            throw new RuntimeException("TeachingHistory not found for id: " + id);
        }
        entity.setId(id);
        return teachingHistoryRepository.save(entity);
    }

    public void delete(UUID id) {
        teachingHistoryRepository.deleteById(id);
    }

    public java.util.List<TeachingHistory> findByProfessorId(UUID professorId) {
        return teachingHistoryRepository.findByProfessorId(professorId);
    }
}

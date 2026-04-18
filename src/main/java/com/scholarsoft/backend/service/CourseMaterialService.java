package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.CourseMaterial;
import com.scholarsoft.backend.repository.CourseMaterialRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CourseMaterialService {

    private final CourseMaterialRepository courseMaterialRepository;

    public CourseMaterialService(CourseMaterialRepository courseMaterialRepository) {
        this.courseMaterialRepository = courseMaterialRepository;
    }

    public List<CourseMaterial> getAll() {
        return courseMaterialRepository.findAll();
    }

    public Optional<CourseMaterial> getById(UUID id) {
        return courseMaterialRepository.findById(id);
    }

    public CourseMaterial create(CourseMaterial entity) {
        return courseMaterialRepository.save(entity);
    }

    public CourseMaterial update(UUID id, CourseMaterial entity) {
        if (!courseMaterialRepository.existsById(id)) {
            throw new RuntimeException("CourseMaterial not found for id: " + id);
        }
        entity.setId(id);
        return courseMaterialRepository.save(entity);
    }

    public void delete(UUID id) {
        courseMaterialRepository.deleteById(id);
    }

    public java.util.List<CourseMaterial> findByCourseId(UUID courseId) {
        return courseMaterialRepository.findByCourseId(courseId);
    }
}

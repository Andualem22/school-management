package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Publication;
import com.scholarsoft.backend.repository.PublicationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PublicationService {

    private final PublicationRepository publicationRepository;

    public PublicationService(PublicationRepository publicationRepository) {
        this.publicationRepository = publicationRepository;
    }

    public List<Publication> getAll() {
        return publicationRepository.findAll();
    }

    public Optional<Publication> getById(UUID id) {
        return publicationRepository.findById(id);
    }

    public Publication create(Publication entity) {
        return publicationRepository.save(entity);
    }

    public Publication update(UUID id, Publication entity) {
        if (!publicationRepository.existsById(id)) {
            throw new RuntimeException("Publication not found for id: " + id);
        }
        entity.setId(id);
        return publicationRepository.save(entity);
    }

    public void delete(UUID id) {
        publicationRepository.deleteById(id);
    }

    public java.util.List<Publication> findByProfessorId(UUID professorId) {
        return publicationRepository.findByProfessorId(professorId);
    }
}

package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Email;
import com.scholarsoft.backend.repository.EmailRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmailService {

    private final EmailRepository emailRepository;

    public EmailService(EmailRepository emailRepository) {
        this.emailRepository = emailRepository;
    }

    public List<Email> getAll() {
        return emailRepository.findAll();
    }

    public Optional<Email> getById(UUID id) {
        return emailRepository.findById(id);
    }

    public Email create(Email entity) {
        return emailRepository.save(entity);
    }

    public Email update(UUID id, Email entity) {
        if (!emailRepository.existsById(id)) {
            throw new RuntimeException("Email not found for id: " + id);
        }
        entity.setId(id);
        return emailRepository.save(entity);
    }

    public void delete(UUID id) {
        emailRepository.deleteById(id);
    }

    public java.util.List<Email> findByFolder(String folder) {
        return emailRepository.findByFolder(folder);
    }
}

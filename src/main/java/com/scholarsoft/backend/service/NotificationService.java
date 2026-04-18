package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Notification;
import com.scholarsoft.backend.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<Notification> getAll() {
        return notificationRepository.findAll();
    }

    public Optional<Notification> getById(UUID id) {
        return notificationRepository.findById(id);
    }

    public Notification create(Notification entity) {
        return notificationRepository.save(entity);
    }

    public Notification update(UUID id, Notification entity) {
        if (!notificationRepository.existsById(id)) {
            throw new RuntimeException("Notification not found for id: " + id);
        }
        entity.setId(id);
        return notificationRepository.save(entity);
    }

    public void delete(UUID id) {
        notificationRepository.deleteById(id);
    }

    public java.util.List<Notification> findByUserId(UUID userId) {
        return notificationRepository.findByUserId(userId);
    }
}

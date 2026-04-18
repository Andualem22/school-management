package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {
    java.util.List<Notification> findByUserId(UUID userId);
    java.util.List<Notification> findByUserIdAndIsRead(UUID userId, Boolean isRead);
}

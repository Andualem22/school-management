package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, UUID> {
    List<ActivityLog> findByRelatedIdAndUserRoleOrderByCreatedAtDesc(UUID relatedId, String userRole);

    List<ActivityLog> findAllByOrderByCreatedAtDesc();
}

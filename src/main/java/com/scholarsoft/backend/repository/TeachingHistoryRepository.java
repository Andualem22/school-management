package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.TeachingHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface TeachingHistoryRepository extends JpaRepository<TeachingHistory, UUID> {
    java.util.List<TeachingHistory> findByProfessorId(UUID professorId);
}

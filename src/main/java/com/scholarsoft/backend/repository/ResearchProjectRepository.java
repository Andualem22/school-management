package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.ResearchProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ResearchProjectRepository extends JpaRepository<ResearchProject, UUID> {
    java.util.List<ResearchProject> findByProfessorId(UUID professorId);
}

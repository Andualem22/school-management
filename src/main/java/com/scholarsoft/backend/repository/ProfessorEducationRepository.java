package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.ProfessorEducation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ProfessorEducationRepository extends JpaRepository<ProfessorEducation, UUID> {
    java.util.List<ProfessorEducation> findByProfessorId(UUID professorId);
}

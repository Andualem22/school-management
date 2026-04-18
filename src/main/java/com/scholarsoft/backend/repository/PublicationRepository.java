package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Publication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface PublicationRepository extends JpaRepository<Publication, UUID> {
    java.util.List<Publication> findByProfessorId(UUID professorId);
}

package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface EmailRepository extends JpaRepository<Email, UUID> {
    java.util.List<Email> findByFolder(String folder);
}

package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.DesignTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DesignTemplateRepository extends JpaRepository<DesignTemplate, UUID> {
    List<DesignTemplate> findByType(DesignTemplate.TemplateType type);
}

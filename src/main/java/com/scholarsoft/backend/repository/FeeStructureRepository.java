package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.FeeStructure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface FeeStructureRepository extends JpaRepository<FeeStructure, UUID> {
    List<FeeStructure> findByIsMandatoryTrue();
    List<FeeStructure> findByCategory(String category);
}

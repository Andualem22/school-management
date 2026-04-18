package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.CourseMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface CourseMaterialRepository extends JpaRepository<CourseMaterial, UUID> {
    java.util.List<CourseMaterial> findByCourseId(UUID courseId);
}

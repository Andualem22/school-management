package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GradeRepository extends JpaRepository<Grade, java.util.UUID> {
    java.util.List<Grade> findByStudentId(java.util.UUID studentId);
}

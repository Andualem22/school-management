package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.StudentActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface StudentActivityRepository extends JpaRepository<StudentActivity, UUID> {
    java.util.List<StudentActivity> findByStudentId(UUID studentId);
    java.util.List<StudentActivity> findByStudentIdAndType(UUID studentId, String type);
}

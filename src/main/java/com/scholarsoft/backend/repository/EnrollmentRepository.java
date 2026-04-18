package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, java.util.UUID> {
    java.util.List<Enrollment> findByStudentId(java.util.UUID studentId);
    java.util.List<Enrollment> findByCourseId(java.util.UUID courseId);
}

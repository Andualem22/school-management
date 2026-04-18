package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
import java.util.UUID;

@Repository
public interface StudentRepository extends JpaRepository<Student, UUID> {
    Optional<Student> findByStudentId(String studentId);
    Optional<Student> findByEmail(String email);
    List<Student> findByDepartmentId(UUID departmentId);
    List<Student> findByStatus(String status);
    List<Student> findByParentUserId(UUID parentUserId);
    
    Optional<Student> findByEmailAndTenantId(String email, UUID tenantId);
}

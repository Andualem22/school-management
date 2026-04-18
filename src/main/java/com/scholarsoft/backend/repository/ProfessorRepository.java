package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, java.util.UUID> {
    Optional<Professor> findByEmployeeId(String employeeId);
    Optional<Professor> findByEmail(String email);
    List<Professor> findByDepartmentId(java.util.UUID departmentId);
}

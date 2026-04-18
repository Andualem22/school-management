package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
import java.util.UUID;

@Repository
public interface CourseRepository extends JpaRepository<Course, UUID> {
    Optional<Course> findByCourseCode(String courseCode);
    List<Course> findByDepartmentEntityId(UUID departmentId);
    List<Course> findByProfessorEntityId(UUID professorId);
}

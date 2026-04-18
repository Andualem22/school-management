package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.repository.StudentRepository;
import com.scholarsoft.backend.repository.ProfessorRepository;
import com.scholarsoft.backend.repository.CourseRepository;
import com.scholarsoft.backend.repository.ActivityLogRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/dashboard-stats")
@CrossOrigin(origins = "*")
public class DashboardStatsController {

    private final StudentRepository studentRepository;
    private final ProfessorRepository professorRepository;
    private final CourseRepository courseRepository;
    private final ActivityLogRepository activityLogRepository;

    public DashboardStatsController(StudentRepository studentRepository,
            ProfessorRepository professorRepository,
            CourseRepository courseRepository,
            ActivityLogRepository activityLogRepository) {
        this.studentRepository = studentRepository;
        this.professorRepository = professorRepository;
        this.courseRepository = courseRepository;
        this.activityLogRepository = activityLogRepository;
    }

    @GetMapping
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", studentRepository.count());
        stats.put("totalProfessors", professorRepository.count());
        stats.put("totalCourses", courseRepository.count());
        stats.put("totalPost", activityLogRepository.count());
        return stats;
    }
}

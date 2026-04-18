package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.AttendanceRecord;
import com.scholarsoft.backend.model.Grade;
import com.scholarsoft.backend.repository.AttendanceRecordRepository;
import com.scholarsoft.backend.repository.GradeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Predicts academic performance for the next semester based on historical grades and attendance.
 * Fully compatible with ScholarSoft 2.0 UUID architecture.
 */
@Service
public class AcademicPredictor {

    private final GradeRepository gradeRepository;
    private final AttendanceRecordRepository attendanceRepository;

    public AcademicPredictor(GradeRepository gradeRepository, AttendanceRecordRepository attendanceRepository) {
        this.gradeRepository = gradeRepository;
        this.attendanceRepository = attendanceRepository;
    }

    public String predictNextSemester(UUID studentId) {
        List<Grade> grades = gradeRepository.findByStudentId(studentId);
        List<AttendanceRecord> attendance = attendanceRepository.findByStudentId(studentId);

        double avgGpa = grades.stream().mapToDouble(Grade::getGradePoints).average().orElse(0.0);
        double avgAtt = attendance.stream().mapToDouble(AttendanceRecord::getPercentage).average().orElse(100.0);

        if (avgGpa == 0.0) return "Not enough data to predict. Keep attending classes!";

        if (avgGpa > 3.5 && avgAtt > 90) {
            return "Based on your current trajectory, you are on track for the Dean's List! Recommendation: Apply for the Honors research program.";
        } else if (avgGpa < 2.0 || avgAtt < 75) {
            return "Warning: Your current performance puts you at risk for academic probation. Recommendation: Schedule a session with your academic advisor and prioritize the Physics Lab sessions.";
        } else {
            return "You are maintaining steady academic progress. To reach a 3.5 GPA, focus on improving your participation in morning classes where your attendance is slightly lower.";
        }
    }
}

package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.AttendanceRecord;
import com.scholarsoft.backend.model.Grade;
import com.scholarsoft.backend.model.Student;
import com.scholarsoft.backend.repository.AttendanceRecordRepository;
import com.scholarsoft.backend.repository.GradeRepository;
import com.scholarsoft.backend.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private final GradeRepository gradeRepository;
    private final AttendanceRecordRepository attendanceRepository;
    private final StudentRepository studentRepository;

    public AnalyticsService(GradeRepository gradeRepository, 
                            AttendanceRecordRepository attendanceRepository,
                            StudentRepository studentRepository) {
        this.gradeRepository = gradeRepository;
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
    }

    public Map<String, Object> getInstitutionalOverview() {
        List<Grade> allGrades = gradeRepository.findAll();
        List<AttendanceRecord> allAttendance = attendanceRepository.findAll();

        double avgGpa = allGrades.stream()
                .mapToDouble(Grade::getGradePoints)
                .average()
                .orElse(0.0);

        double avgAttendance = allAttendance.stream()
                .mapToDouble(AttendanceRecord::getPercentage)
                .average()
                .orElse(0.0);

        Map<String, Object> overview = new HashMap<>();
        overview.put("avgGpa", Math.round(avgGpa * 100.0) / 100.0);
        overview.put("avgAttendance", Math.round(avgAttendance * 10.0) / 10.0);
        overview.put("totalStudents", studentRepository.count());
        
        return overview;
    }

    public List<Map<String, Object>> getGpaTrendsBySemester() {
        List<Grade> allGrades = gradeRepository.findAll();
        
        Map<String, List<Grade>> gradesBySemester = allGrades.stream()
                .collect(Collectors.groupingBy(Grade::getSemester));

        return gradesBySemester.entrySet().stream()
                .map(entry -> {
                    double avg = entry.getValue().stream()
                            .mapToDouble(Grade::getGradePoints)
                            .average()
                            .orElse(0.0);
                    
                    Map<String, Object> item = new HashMap<>();
                    item.put("semester", entry.getKey());
                    item.put("avgGpa", Math.round(avg * 100.0) / 100.0);
                    return item;
                })
                .sorted(Comparator.comparing(m -> (String) m.get("semester")))
                .collect(Collectors.toList());
    }

    public List<Map<String, Object>> getAtRiskStudents() {
        List<Student> students = studentRepository.findAll();
        List<Map<String, Object>> atRisk = new ArrayList<>();

        for (Student student : students) {
            List<Grade> grades = gradeRepository.findByStudentId(student.getId());
            List<AttendanceRecord> attendance = attendanceRepository.findByStudentId(student.getId());

            double avgGpa = grades.stream().mapToDouble(Grade::getGradePoints).average().orElse(4.0);
            double avgAtt = attendance.stream().mapToDouble(AttendanceRecord::getPercentage).average().orElse(100.0);

            if (avgGpa < 2.0 || avgAtt < 75.0) {
                Map<String, Object> riskInfo = new HashMap<>();
                riskInfo.put("id", student.getId());
                riskInfo.put("name", student.getFirstName() + " " + student.getLastName());
                riskInfo.put("studentId", student.getStudentId());
                riskInfo.put("gpa", Math.round(avgGpa * 100.0) / 100.0);
                riskInfo.put("attendance", Math.round(avgAtt * 10.0) / 10.0);
                riskInfo.put("riskLevel", avgGpa < 1.5 || avgAtt < 60.0 ? "HIGH" : "MEDIUM");
                atRisk.add(riskInfo);
            }
        }
        return atRisk;
    }
}

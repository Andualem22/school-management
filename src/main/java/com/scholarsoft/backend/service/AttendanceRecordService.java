package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.AttendanceRecord;
import com.scholarsoft.backend.repository.AttendanceRecordRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceRecordService {

    private final AttendanceRecordRepository attendanceRecordRepository;

    public AttendanceRecordService(AttendanceRecordRepository attendanceRecordRepository) {
        this.attendanceRecordRepository = attendanceRecordRepository;
    }

    public List<AttendanceRecord> getAll() {
        return attendanceRecordRepository.findAll();
    }

    public java.util.Optional<AttendanceRecord> getById(java.util.UUID id) {
        return attendanceRecordRepository.findById(id);
    }

    public AttendanceRecord create(AttendanceRecord entity) {
        return attendanceRecordRepository.save(entity);
    }

    public AttendanceRecord update(java.util.UUID id, AttendanceRecord entity) {
        if (!attendanceRecordRepository.existsById(id)) {
            throw new RuntimeException("AttendanceRecord not found for id: " + id);
        }
        return attendanceRecordRepository.save(entity);
    }

    public void delete(java.util.UUID id) {
        attendanceRecordRepository.deleteById(id);
    }

    public java.util.List<AttendanceRecord> findByStudentId(java.util.UUID studentId) {
        return attendanceRecordRepository.findByStudentId(studentId);
    }
}

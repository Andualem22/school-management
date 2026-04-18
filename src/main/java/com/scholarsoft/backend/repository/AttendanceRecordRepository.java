package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.AttendanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, java.util.UUID> {
    java.util.List<AttendanceRecord> findByStudentId(java.util.UUID studentId);
}

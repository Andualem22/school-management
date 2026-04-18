package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.AttendanceRecord;
import com.scholarsoft.backend.service.AttendanceRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendance-records")
@CrossOrigin(origins = "*")
public class AttendanceRecordController {

    private final AttendanceRecordService attendanceRecordService;

    public AttendanceRecordController(AttendanceRecordService attendanceRecordService) {
        this.attendanceRecordService = attendanceRecordService;
    }

    @GetMapping
    public List<AttendanceRecord> getAll() {
        return attendanceRecordService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttendanceRecord> getById(@PathVariable java.util.UUID id) {
        return attendanceRecordService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public AttendanceRecord create(@RequestBody AttendanceRecord entity) {
        return attendanceRecordService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceRecord> update(@PathVariable java.util.UUID id, @RequestBody AttendanceRecord entity) {
        try {
            return ResponseEntity.ok(attendanceRecordService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable java.util.UUID id) {
        attendanceRecordService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByStudent/{studentId}")
    public java.util.List<AttendanceRecord> findByStudentId(@PathVariable java.util.UUID studentId) {
        return attendanceRecordService.findByStudentId(studentId);
    }
}

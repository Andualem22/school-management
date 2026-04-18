package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.ActivityLog;
import com.scholarsoft.backend.repository.ActivityLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/activities")
@CrossOrigin(origins = "*")
public class ActivityLogController {

    @Autowired
    private ActivityLogRepository activityLogRepository;

    @GetMapping
    public List<ActivityLog> getAllActivities() {
        return activityLogRepository.findAllByOrderByCreatedAtDesc();
    }

    @GetMapping("/professor/{id}")
    public List<ActivityLog> getProfessorActivities(@PathVariable UUID id) {
        return activityLogRepository.findByRelatedIdAndUserRoleOrderByCreatedAtDesc(id, "PROFESSOR");
    }

    @GetMapping("/student/{id}")
    public List<ActivityLog> getStudentActivities(@PathVariable UUID id) {
        return activityLogRepository.findByRelatedIdAndUserRoleOrderByCreatedAtDesc(id, "STUDENT");
    }

    @PostMapping
    public ActivityLog createActivity(@RequestBody ActivityLog activity) {
        return activityLogRepository.save(activity);
    }
}

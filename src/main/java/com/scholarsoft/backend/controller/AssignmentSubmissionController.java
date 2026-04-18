package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.AssignmentSubmission;
import com.scholarsoft.backend.repository.AssignmentSubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/submissions")
@CrossOrigin(origins = "*")
public class AssignmentSubmissionController {

    @Autowired
    private AssignmentSubmissionRepository submissionRepository;

    @GetMapping
    public List<AssignmentSubmission> getAllSubmissions() {
        return submissionRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssignmentSubmission> getSubmissionById(@PathVariable UUID id) {
        return submissionRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/assignment/{assignmentId}")
    public List<AssignmentSubmission> getSubmissionsByAssignment(@PathVariable UUID assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    @GetMapping("/student/{studentId}")
    public List<AssignmentSubmission> getSubmissionsByStudent(@PathVariable UUID studentId) {
        return submissionRepository.findByStudentId(studentId);
    }

    @GetMapping("/check/{assignmentId}/{studentId}")
    public List<AssignmentSubmission> checkSubmission(@PathVariable UUID assignmentId, @PathVariable UUID studentId) {
        return submissionRepository.findByAssignmentIdAndStudentId(assignmentId, studentId);
    }

    @PostMapping
    public AssignmentSubmission createSubmission(@RequestBody AssignmentSubmission submission) {
        submission.setSubmissionDate(LocalDateTime.now());
        return submissionRepository.save(submission);
    }

    @PutMapping("/{id}/grade")
    public ResponseEntity<AssignmentSubmission> updateGrade(
            @PathVariable UUID id, 
            @RequestParam Double grade, 
            @RequestParam(required = false) String feedback) {
        return submissionRepository.findById(id)
                .map(submission -> {
                    submission.setGrade(grade);
                    submission.setFeedback(feedback);
                    submission.setStatus("GRADED");
                    return ResponseEntity.ok(submissionRepository.save(submission));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

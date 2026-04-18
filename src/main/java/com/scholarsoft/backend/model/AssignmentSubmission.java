package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "assignment_submissions")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AssignmentSubmission extends BaseEntity {

    @Column(nullable = false)
    private java.util.UUID assignmentId;

    @Column(nullable = false)
    private java.util.UUID studentId;
    
    private LocalDateTime submissionDate;
    private String fileUrl;
    
    private Double grade;
    
    @Column(columnDefinition = "TEXT")
    private String feedback;
    
    private String status; // e.g. SUBMITTED, GRADED, LATE

    @PrePersist
    protected void onCreate() {
        if (submissionDate == null) submissionDate = LocalDateTime.now();
        if (status == null) status = "SUBMITTED";
    }
}

package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "activity_logs")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ActivityLog extends BaseEntity {

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String activityType; // e.g., "COURSE", "ENROLLMENT", "AWARD", "EVENT", "PUBLICATION"

    private String icon; // Bootstrap icon class name
    private String color; // color keyword (primary, success, warning, info, etc.)

    private String userName; // e.g., "Prof. Sarah Johnson" or "Student John Doe"
    private String userRole; // e.g., "PROFESSOR", "STUDENT", "SYSTEM"

    private java.util.UUID relatedId; // ID of the professor or student this is about
}

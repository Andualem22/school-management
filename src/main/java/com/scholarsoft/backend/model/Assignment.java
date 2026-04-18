package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "assignments")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Assignment extends BaseEntity {

    @Column(nullable = false)
    private java.util.UUID courseId;

    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    private Integer points;
    private java.time.LocalDateTime dueDate;
    private String attachmentUrl;

    // Integration Fields
    private String externalId; // ID in Google Classroom
    private String syncStatus; // PENDING, SYNCED, ERROR
    private java.time.LocalDateTime lastSyncedAt;
}

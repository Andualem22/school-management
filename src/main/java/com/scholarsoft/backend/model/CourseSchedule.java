package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "course_schedules")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CourseSchedule extends BaseEntity {

    @Column(nullable = false)
    private UUID courseId;

    @Column(nullable = false)
    private UUID professorId;

    @Enumerated(EnumType.STRING)
    private DayOfWeek dayOfWeek;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    private String room;
    private String status; // e.g. "ACTIVE", "CANCELLED"
    
    // Virtual Class Support
    @Builder.Default
    private Boolean isVirtual = false;
    private String zoomLink;

    @PrePersist
    protected void onCreate() {
        if (isVirtual == null) isVirtual = false;
    }
}

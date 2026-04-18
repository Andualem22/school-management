package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "student_activities")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class StudentActivity extends BaseEntity {

    private java.util.UUID studentId;
    private String type; // club, achievement, timeline
    private String name;
    private String role;
    @Lob
    private String description;
    private LocalDate startDate;
    private LocalDate date;
    private Boolean isActive;

}

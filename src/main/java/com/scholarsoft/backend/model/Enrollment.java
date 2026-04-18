package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "enrollments")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Enrollment extends BaseEntity {

    private java.util.UUID studentId;
    private java.util.UUID courseId;
    private String courseCode;
    private String courseName;
    private String instructor;
    private Integer credits;
    private String schedule;
    private String room;
    private String status;
    private LocalDate enrollmentDate;
}

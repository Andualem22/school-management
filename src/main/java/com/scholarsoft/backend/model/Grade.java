package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "grades")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Grade extends BaseEntity {

    private java.util.UUID studentId;
    private String courseCode;
    private String courseName;
    private String semester;
    private String grade;
    private Double gradePoints;
    private Integer credits;
}

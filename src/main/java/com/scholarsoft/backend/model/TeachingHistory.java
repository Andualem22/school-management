package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "teaching_history")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class TeachingHistory extends BaseEntity {

    private java.util.UUID professorId;
    private String courseCode;
    private String courseName;
    private String semester;
    private Integer students;
    private String avgGrade;
    private Double rating;

}

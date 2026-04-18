package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "courses")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Course extends BaseEntity {

    @Column(unique = true, nullable = false)
    private String courseCode;

    @Column(nullable = false)
    private String title;

    private String department;
    private String professor;
    private Integer credits;
    private String duration;
    private Integer maxStudents;
    private Integer studentsCount;
    private String prerequisites;
    private String semester;
    private String courseType;
    private String enrollmentType;
    private String icon;
    private String fill;
    private String status;
    private String courseImage;
    private String location;
    private String classroom;
    private String startTime;
    private String endTime;

    @Column(columnDefinition = "TEXT")
    private String classDays; // Stored as JSON array string

    @Column(columnDefinition = "TEXT")
    private String learningObjectives; // Stored as JSON array string

    @Lob
    private String description;

    // Fees
    @Column(precision = 10, scale = 2)
    private BigDecimal courseFee;
    @Column(precision = 10, scale = 2)
    private BigDecimal labFee;
    @Column(precision = 10, scale = 2)
    private BigDecimal materialFee;

    // Boolean flags
    private Boolean onlineAvailable;
    private Boolean certificateOffered;
    private Boolean recordedLectures;
    private Boolean requiresLab;
    private Boolean hasWaitlist;
    private Boolean isMandatory;
    private Boolean auditAllowed;
    private Boolean crossListed;
    private Boolean hasPrerequisites;
    private Boolean isGraded;
    private Boolean droppable;


    // Relationships
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department departmentEntity;

    @ManyToOne
    @JoinColumn(name = "professor_id")
    private Professor professorEntity;

}

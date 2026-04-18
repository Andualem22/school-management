package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "professors")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Professor extends BaseEntity {

    @Column(unique = true, nullable = false)
    private String employeeId;

    private String title;
    private String firstName;
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;
    private LocalDate dateOfBirth;
    private String gender;
    private String address;
    private String avatarColor;
    private String avatar;

    // Professional info
    private String position;
    private String employmentType;
    private LocalDate joiningDate;
    @Column(precision = 10, scale = 2)
    private BigDecimal salary;
    private String highestDegree;
    private String specialization;
    private String university;
    private Integer graduationYear;
    private Integer experience;
    private String office;
    private String subjects;
    private String officeHours;
    private Double rating;
    private Integer reviews;

    @Lob
    private String bio;

    @Column(columnDefinition = "TEXT")
    private String researchInterests; // Stored as JSON array string

    // Boolean flags
    private Boolean isTenured;
    private Boolean isAdvisor;
    private Boolean isResearchActive;
    private Boolean acceptingStudents;
    private Boolean isOnSabbatical;
    private Boolean hasFunding;
    private Boolean isCommitteeHead;
    private Boolean canSupervisePhD;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}

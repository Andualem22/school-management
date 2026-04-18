package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "departments")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Department extends BaseEntity {

    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private String name;

    private String description;
    private java.util.UUID headOfDepartmentId;

    private String departmentStatus;
    private Integer establishedYear;

    // Head info (flat fields)
    private String headName;
    private String headTitle;
    private String headEmail;
    private String headPhone;
    private String officeLocation;
    private LocalDate appointmentDate;

    // Capacity
    private Integer currentStudents;
    private Integer maxCapacity;
    private Integer facultyCount;

    // Budget
    @Column(precision = 12, scale = 2)
    private BigDecimal annualBudget;
    private String budgetYear;

    // Online presence
    private String departmentWebsite;
    private String socialMedia;

    // Boolean flags
    private Boolean allowOnlineApplication;
    private Boolean enableNotifications;
    private Boolean publiclyVisible;
    private Boolean acceptingApplications;
    private Boolean hasGraduateProgram;
    private Boolean hasDoctoralProgram;
    private Boolean hasFundedResearch;
    private Boolean isAccredited;
}

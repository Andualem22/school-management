package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "students")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Student extends BaseEntity {

    @Column(unique = true, nullable = false)
    private String studentId;

    private String firstName;
    private String lastName;
    private java.util.UUID parentUserId;

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;
    private String parentPhone;
    private LocalDate dateOfBirth;
    private String gender;
    private String address;
    private String city;
    private String state;
    private String postalCode;
    private String username;
    private String avatarColor;
    private String avatar;
    private Integer age;

    // Academic info
    private String course;
    private String program;
    private String year;
    private String status;
    private String accountStatus;
    private String role;
    private LocalDate enrollmentDate;
    private LocalDate graduationDate;
    private String advisor;

    // Social links
    private String facebook;
    private String twitter;
    private String linkedin;
    private String instagram;
    private String website;
    private String github;

    // Emergency contact
    private String emergencyContactName;
    private String emergencyContactRelation;
    private String emergencyContactPhone;

    // Boolean flags
    private Boolean honorRoll;
    private Boolean isScholarship;
    private Boolean isInternational;
    private Boolean isTransferStudent;
    private Boolean hasDisability;
    private Boolean isVeteran;
    private Boolean emailVerified;
    private Boolean profileComplete;
    private Boolean libraryAccess;
    private Boolean labAccess;
    private Boolean dormResident;

    // Relationships
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}

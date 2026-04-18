package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class User extends BaseEntity {

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    private String firstName;
    private String lastName;
    private String avatar;

    private Boolean isActive;
    private Boolean emailVerified;

    private LocalDateTime lastLogin;

    // Optional FK to student/professor
    private java.util.UUID studentId;
    private java.util.UUID professorId;

    // HR / Personnel Fields
    private String phone;
    private String department;
    private String jobTitle;
    private String gender;
    private String joiningDate;

    // Mobile Hardening Fields
    private String fcmToken;
    private String deviceType; // e.g., iOS, Android
    private LocalDateTime lastActiveDevice;

    public enum UserRole {
        ADMIN, STUDENT, PROFESSOR, STAFF, PARENT
    }

    @PrePersist
    protected void onCreate() {
        super.onCreate();
        if (isActive == null) isActive = true;
    }
}

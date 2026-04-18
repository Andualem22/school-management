package com.scholarsoft.backend.dto;

import java.util.UUID;

public record StudentSummaryDTO(
    UUID id,
    String studentId,
    String firstName,
    String lastName,
    String departmentName,
    String avatarUrl,
    Double gpa
) {}

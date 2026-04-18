package com.scholarsoft.backend.dto;

public record DeviceRegistrationDTO(
    String fcmToken,
    String deviceType
) {}

package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.dto.DeviceRegistrationDTO;
import com.scholarsoft.backend.model.User;
import com.scholarsoft.backend.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/mobile")
@CrossOrigin(origins = "*")
public class MobileAuthController {

    private final UserRepository userRepository;

    public MobileAuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register-device")
    public ResponseEntity<Void> registerDevice(@RequestBody DeviceRegistrationDTO registration) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        
        return userRepository.findByEmail(email)
                .map(user -> {
                    user.setFcmToken(registration.fcmToken());
                    user.setDeviceType(registration.deviceType());
                    user.setLastActiveDevice(LocalDateTime.now());
                    userRepository.save(user);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

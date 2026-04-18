package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.CourseSchedule;
import com.scholarsoft.backend.model.IntegrationConfig;
import com.scholarsoft.backend.repository.IntegrationConfigRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ZoomService {

    private final IntegrationConfigRepository configRepository;

    public ZoomService(IntegrationConfigRepository configRepository) {
        this.configRepository = configRepository;
    }

    /**
     * Simulates creating a Zoom meeting for a course schedule.
     */
    public String createMeeting(CourseSchedule schedule) {
        Optional<IntegrationConfig> config = configRepository.findByProviderAndTenantId("ZOOM", schedule.getTenantId());

        if (config.isEmpty() || !config.get().getIsEnabled()) {
            return null; // Integration not active
        }

        // Simulating Meeting Creation API
        String meetingId = java.util.UUID.randomUUID().toString().replaceAll("-", "").substring(0, 11);
        return "https://zoom.us/j/" + meetingId;
    }
}

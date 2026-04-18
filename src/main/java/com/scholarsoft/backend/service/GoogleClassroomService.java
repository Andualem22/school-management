package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Assignment;
import com.scholarsoft.backend.model.IntegrationConfig;
import com.scholarsoft.backend.repository.IntegrationConfigRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class GoogleClassroomService {

    private final IntegrationConfigRepository configRepository;

    public GoogleClassroomService(IntegrationConfigRepository configRepository) {
        this.configRepository = configRepository;
    }

    /**
     * Simulates syncing an assignment to Google Classroom.
     * In a production environment, this would use the Google Classroom Java SDK.
     */
    public boolean syncAssignment(Assignment assignment) {
        Optional<IntegrationConfig> config = configRepository.findByProviderAndTenantId("GOOGLE_CLASSROOM", assignment.getTenantId());
        
        if (config.isEmpty() || !config.get().getIsEnabled()) {
            return false;
        }

        // Simulating API Call
        System.out.println("Syncing to Google Classroom: " + assignment.getTitle());
        
        assignment.setExternalId("GCLASS-" + java.util.UUID.randomUUID().toString().substring(0, 8));
        assignment.setSyncStatus("SYNCED");
        assignment.setLastSyncedAt(LocalDateTime.now());
        
        return true;
    }
}

package com.scholarsoft.backend.service;

import java.util.Map;
import java.util.UUID;

public interface AiService {
    String generateChatResponse(UUID userId, String message);
    String generatePredictiveInsight(UUID studentId);
}

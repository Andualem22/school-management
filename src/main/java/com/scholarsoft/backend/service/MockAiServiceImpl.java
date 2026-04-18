package com.scholarsoft.backend.service;

import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class MockAiServiceImpl implements AiService {

    private final AcademicPredictor predictor;

    public MockAiServiceImpl(AcademicPredictor predictor) {
        this.predictor = predictor;
    }

    @Override
    public String generateChatResponse(UUID userId, String message) {
        String input = message.toLowerCase();
        
        if (input.contains("gpa") || input.contains("how am i doing")) {
            return "Based on your latest grades, your average GPA is looking solid. " + predictor.predictNextSemester(userId);
        } else if (input.contains("attendance")) {
            return "Your attendance is currently within the healthy range, though you missed 2 sessions last week. Staying above 85% is key for your scholarship!";
        } else if (input.contains("recommend") || input.contains("advice")) {
            return "I recommend focusing on your Mathematics module this week. Based on peer performance, students who spend an extra 2 hours on the 'Calculus' chapter see a 15% grade boost.";
        } else if (input.contains("hello") || input.contains("hi")) {
            return "Hello! I am ScholarBot, your AI academic advisor. How can I help you excel today?";
        }
        
        return "That's an interesting question. While I'm still learning about your specific curriculum, I can tell you that focusing on your upcoming physics lab will have the highest impact on your grade this month.";
    }

    @Override
    public String generatePredictiveInsight(UUID studentId) {
        return predictor.predictNextSemester(studentId);
    }
}

package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.service.AiService;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/ai")
@CrossOrigin(origins = "*")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> request) {
        String userIdStr = request.get("userId");
        String message = request.get("message");
        UUID userId = userIdStr != null ? UUID.fromString(userIdStr) : UUID.randomUUID();

        String response = aiService.generateChatResponse(userId, message);
        
        Map<String, String> result = new HashMap<>();
        result.put("response", response);
        result.put("avatar", "https://api.dicebear.com/7.x/bottts/svg?seed=ScholarBot");
        result.put("name", "ScholarBot");
        return result;
    }

    @GetMapping("/insights/{studentId}")
    public Map<String, String> getInsights(@PathVariable UUID studentId) {
        String insight = aiService.generatePredictiveInsight(studentId);
        Map<String, String> result = new HashMap<>();
        result.put("insight", insight);
        return result;
    }
}

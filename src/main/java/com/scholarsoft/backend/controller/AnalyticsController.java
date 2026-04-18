package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/analytics")
@CrossOrigin(origins = "*")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/overview")
    public Map<String, Object> getOverview() {
        return analyticsService.getInstitutionalOverview();
    }

    @GetMapping("/gpa-trends")
    public List<Map<String, Object>> getGpaTrends() {
        return analyticsService.getGpaTrendsBySemester();
    }

    @GetMapping("/at-risk")
    public List<Map<String, Object>> getAtRisk() {
        return analyticsService.getAtRiskStudents();
    }
}

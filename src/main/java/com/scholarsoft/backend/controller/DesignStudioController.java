package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.DesignTemplate;
import com.scholarsoft.backend.repository.DesignTemplateRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/design")
@CrossOrigin(origins = "*")
public class DesignStudioController {

    private final DesignTemplateRepository templateRepository;

    public DesignStudioController(DesignTemplateRepository templateRepository) {
        this.templateRepository = templateRepository;
    }

    @GetMapping("/templates")
    public List<DesignTemplate> getAllTemplates() {
        return templateRepository.findAll();
    }

    @GetMapping("/templates/{type}")
    public List<DesignTemplate> getTemplatesByType(@PathVariable DesignTemplate.TemplateType type) {
        return templateRepository.findByType(type);
    }

    @PostMapping("/templates")
    public DesignTemplate saveTemplate(@RequestBody DesignTemplate template) {
        return templateRepository.save(template);
    }

    @DeleteMapping("/templates/{id}")
    public ResponseEntity<Void> deleteTemplate(@PathVariable UUID id) {
        templateRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

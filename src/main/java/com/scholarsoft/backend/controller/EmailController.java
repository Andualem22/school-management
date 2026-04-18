package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.Email;
import com.scholarsoft.backend.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/mailbox")
@CrossOrigin(origins = "*")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping
    public List<Email> getAll() {
        return emailService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Email> getById(@PathVariable UUID id) {
        return emailService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Email create(@RequestBody Email entity) {
        return emailService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Email> update(@PathVariable UUID id, @RequestBody Email entity) {
        try {
            return ResponseEntity.ok(emailService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        emailService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByFolder/{folder}")
    public List<Email> findByFolder(@PathVariable String folder) {
        return emailService.findByFolder(folder);
    }
}

package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.Payment;
import com.scholarsoft.backend.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public List<Payment> getAll() {
        return paymentService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getById(@PathVariable java.util.UUID id) {
        return paymentService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Payment create(@RequestBody Payment entity) {
        return paymentService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Payment> update(@PathVariable java.util.UUID id, @RequestBody Payment entity) {
        try {
            return ResponseEntity.ok(paymentService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable java.util.UUID id) {
        paymentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getByStudent/{studentId}")
    public java.util.List<Payment> findByStudentId(@PathVariable java.util.UUID studentId) {
        return paymentService.findByStudentId(studentId);
    }

    @GetMapping("/getByCourse/{courseId}")
    public java.util.List<Payment> findByCourseId(@PathVariable java.util.UUID courseId) {
        return paymentService.findByCourseId(courseId);
    }
}

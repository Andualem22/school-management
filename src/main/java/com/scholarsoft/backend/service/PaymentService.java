package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Payment;
import com.scholarsoft.backend.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public List<Payment> getAll() {
        return paymentRepository.findAll();
    }

    public java.util.Optional<Payment> getById(java.util.UUID id) {
        return paymentRepository.findById(id);
    }

    public Payment create(Payment entity) {
        return paymentRepository.save(entity);
    }

    public Payment update(java.util.UUID id, Payment entity) {
        if (!paymentRepository.existsById(id)) {
            throw new RuntimeException("Payment not found for id: " + id);
        }
        return paymentRepository.save(entity);
    }

    public void delete(java.util.UUID id) {
        paymentRepository.deleteById(id);
    }

    public java.util.List<Payment> findByStudentId(java.util.UUID studentId) {
        return paymentRepository.findByStudentId(studentId);
    }

    public java.util.List<Payment> findByCourseId(java.util.UUID courseId) {
        return paymentRepository.findByCourseId(courseId);
    }
}

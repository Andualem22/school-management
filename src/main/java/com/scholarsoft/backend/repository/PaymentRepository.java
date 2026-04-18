package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, java.util.UUID> {
    java.util.List<Payment> findByStudentId(java.util.UUID studentId);
    java.util.List<Payment> findByCourseId(java.util.UUID courseId);
}

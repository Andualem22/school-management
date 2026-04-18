package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, UUID> {
    List<Invoice> findByStudentId(UUID studentId);
    List<Invoice> findByStatus(Invoice.InvoiceStatus status);
}

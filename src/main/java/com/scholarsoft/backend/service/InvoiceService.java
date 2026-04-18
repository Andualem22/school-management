package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.FeeStructure;
import com.scholarsoft.backend.model.Invoice;
import com.scholarsoft.backend.model.Student;
import com.scholarsoft.backend.repository.FeeStructureRepository;
import com.scholarsoft.backend.repository.InvoiceRepository;
import com.scholarsoft.backend.security.TenantContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final FeeStructureRepository feeStructureRepository;

    public InvoiceService(InvoiceRepository invoiceRepository, FeeStructureRepository feeStructureRepository) {
        this.invoiceRepository = invoiceRepository;
        this.feeStructureRepository = feeStructureRepository;
    }

    @Transactional
    public Invoice generateTuitionInvoice(Student student) {
        // Find mandatory fees for the current academic year/program
        List<FeeStructure> mandatoryFees = feeStructureRepository.findByIsMandatoryTrue();
        
        BigDecimal total = mandatoryFees.stream()
                .map(FeeStructure::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        String invoiceNum = "INV-" + LocalDate.now().getYear() + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Invoice invoice = Invoice.builder()
                .invoiceNumber(invoiceNum)
                .studentId(student.getId())
                .totalAmount(total)
                .balanceAmount(total)
                .paidAmount(BigDecimal.ZERO)
                .dueDate(LocalDate.now().plusDays(30))
                .status(Invoice.InvoiceStatus.ISSUED)
                .description("Tuition and Mandatory Fees for Academic Year 2026")
                .build();
        
        // Ensure tenantId is set from context
        invoice.setTenantId(TenantContext.getCurrentTenant());

        return invoiceRepository.save(invoice);
    }

    public List<Invoice> getStudentInvoices(UUID studentId) {
        return invoiceRepository.findByStudentId(studentId);
    }
}

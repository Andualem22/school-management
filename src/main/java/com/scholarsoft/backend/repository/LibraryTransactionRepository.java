package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.LibraryTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

import java.util.UUID;

@Repository
public interface LibraryTransactionRepository extends JpaRepository<LibraryTransaction, UUID> {
    List<LibraryTransaction> findByStudentId(UUID studentId);
    List<LibraryTransaction> findByStudentIdAndStatus(UUID studentId, LibraryTransaction.TransactionStatus status);
    List<LibraryTransaction> findByAssetIdAndStatus(UUID assetId, LibraryTransaction.TransactionStatus status);
}

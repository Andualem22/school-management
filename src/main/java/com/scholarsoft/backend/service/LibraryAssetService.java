package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.LibraryAsset;
import com.scholarsoft.backend.model.LibraryTransaction;
import com.scholarsoft.backend.repository.LibraryAssetRepository;
import com.scholarsoft.backend.repository.LibraryTransactionRepository;
import com.scholarsoft.backend.exception.GlobalExceptionHandler.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LibraryAssetService {

    private final LibraryAssetRepository libraryAssetRepository;
    private final LibraryTransactionRepository transactionRepository;

    public LibraryAssetService(LibraryAssetRepository libraryAssetRepository, 
                               LibraryTransactionRepository transactionRepository) {
        this.libraryAssetRepository = libraryAssetRepository;
        this.transactionRepository = transactionRepository;
    }

    public List<LibraryAsset> borrowAsset(UUID assetId, UUID studentId) {
        LibraryAsset asset = libraryAssetRepository.findById(assetId)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));

        if (asset.getCopies() <= 0) {
            throw new RuntimeException("No copies available for borrowing");
        }

        // Check if student already has 5 books
        long activeLoans = transactionRepository.findByStudentIdAndStatus(studentId, 
                LibraryTransaction.TransactionStatus.BORROWED).size();
        if (activeLoans >= 5) {
            throw new RuntimeException("Maximum loan limit reached (5 books)");
        }

        // Create transaction
        LibraryTransaction transaction = 
                LibraryTransaction.builder()
                .assetId(assetId)
                .studentId(studentId)
                .status(LibraryTransaction.TransactionStatus.BORROWED)
                .build();
        transactionRepository.save(transaction);

        // Update asset
        asset.setCopies(asset.getCopies() - 1);
        if (asset.getCopies() == 0) {
            asset.setStatus("BORROWED");
        }
        libraryAssetRepository.save(asset);

        return getAll();
    }

    public void returnAsset(UUID transactionId) {
        LibraryTransaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));
        
        if (transaction.getStatus() == LibraryTransaction.TransactionStatus.RETURNED) {
            return; // Already returned
        }

        LibraryAsset asset = libraryAssetRepository.findById(transaction.getAssetId())
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));

        // Update transaction
        transaction.setReturnDate(java.time.LocalDate.now());
        transaction.setStatus(LibraryTransaction.TransactionStatus.RETURNED);
        transactionRepository.save(transaction);

        // Update asset
        asset.setCopies(asset.getCopies() + 1);
        asset.setStatus("AVAILABLE");
        libraryAssetRepository.save(asset);
    }

    public List<LibraryAsset> getAll() {
        return libraryAssetRepository.findAll();
    }

    public Optional<LibraryAsset> getById(UUID id) {
        return libraryAssetRepository.findById(id);
    }

    public LibraryAsset create(LibraryAsset entity) {
        return libraryAssetRepository.save(entity);
    }

    public LibraryAsset update(UUID id, LibraryAsset entity) {
        if (!libraryAssetRepository.existsById(id)) {
            throw new ResourceNotFoundException("LibraryAsset not found for id: " + id);
        }
        entity.setId(id);
        return libraryAssetRepository.save(entity);
    }

    public void delete(UUID id) {
        libraryAssetRepository.deleteById(id);
    }
}

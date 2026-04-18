package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.LibraryAsset;
import com.scholarsoft.backend.model.LibraryTransaction;
import com.scholarsoft.backend.repository.LibraryTransactionRepository;
import com.scholarsoft.backend.service.LibraryAssetService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/library/transactions")
@CrossOrigin(origins = "*")
public class LibraryTransactionController {

    private final LibraryAssetService libraryAssetService;
    private final LibraryTransactionRepository transactionRepository;

    public LibraryTransactionController(LibraryAssetService libraryAssetService,
                                        LibraryTransactionRepository transactionRepository) {
        this.libraryAssetService = libraryAssetService;
        this.transactionRepository = transactionRepository;
    }

    @PostMapping("/borrow/{assetId}/{studentId}")
    public java.util.List<com.scholarsoft.backend.model.LibraryAsset> borrow(@PathVariable java.util.UUID assetId, @PathVariable java.util.UUID studentId) {
        return libraryAssetService.borrowAsset(assetId, studentId);
    }

    @PostMapping("/return/{transactionId}")
    public void returnAsset(@PathVariable java.util.UUID transactionId) {
        libraryAssetService.returnAsset(transactionId);
    }

    @GetMapping("/student/{studentId}")
    public java.util.List<LibraryTransaction> getByStudent(@PathVariable java.util.UUID studentId) {
        return transactionRepository.findByStudentId(studentId);
    }
}

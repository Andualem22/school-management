package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.LibraryAsset;
import com.scholarsoft.backend.service.LibraryAssetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/library")
@CrossOrigin(origins = "*")
public class LibraryAssetController {

    private final LibraryAssetService libraryAssetService;

    public LibraryAssetController(LibraryAssetService libraryAssetService) {
        this.libraryAssetService = libraryAssetService;
    }

    @GetMapping
    public List<LibraryAsset> getAll() {
        return libraryAssetService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LibraryAsset> getById(@PathVariable UUID id) {
        return libraryAssetService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public LibraryAsset create(@RequestBody LibraryAsset entity) {
        return libraryAssetService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LibraryAsset> update(@PathVariable UUID id, @RequestBody LibraryAsset entity) {
        try {
            return ResponseEntity.ok(libraryAssetService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        libraryAssetService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

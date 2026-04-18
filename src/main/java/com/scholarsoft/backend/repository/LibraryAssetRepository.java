package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.LibraryAsset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibraryAssetRepository extends JpaRepository<LibraryAsset, java.util.UUID> {

}

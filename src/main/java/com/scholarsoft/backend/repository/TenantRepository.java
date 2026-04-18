package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, UUID> {
    java.util.Optional<Tenant> findBySubdomain(String subdomain);
}

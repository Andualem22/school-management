package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
    java.util.List<User> findByRoleIn(java.util.Collection<User.UserRole> roles);
    
    Optional<User> findByEmailAndTenantId(String email, UUID tenantId);
}

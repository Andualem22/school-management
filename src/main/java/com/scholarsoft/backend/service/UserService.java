package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.User;
import com.scholarsoft.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public List<User> getStaffUsers() {
        return userRepository.findByRoleIn(List.of(User.UserRole.ADMIN, User.UserRole.STAFF));
    }

    public java.util.Optional<User> getById(java.util.UUID id) {
        return userRepository.findById(id);
    }

    public User create(User entity) {
        return userRepository.save(entity);
    }

    public User update(java.util.UUID id, User entity) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found for id: " + id);
        }
        entity.setId(id);
        return userRepository.save(entity);
    }

    public void delete(java.util.UUID id) {
        userRepository.deleteById(id);
    }
}

package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.User;
import com.scholarsoft.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAll() {
        return userService.getAll();
    }

    @GetMapping("/staff")
    public List<User> getStaff() {
        return userService.getStaffUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable java.util.UUID id) {
        return userService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public User create(@RequestBody User entity) {
        return userService.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable java.util.UUID id, @RequestBody User entity) {
        try {
            return ResponseEntity.ok(userService.update(id, entity));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable java.util.UUID id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Department;
import com.scholarsoft.backend.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    public java.util.Optional<Department> getById(java.util.UUID id) {
        return departmentRepository.findById(id);
    }

    public Department create(Department entity) {
        return departmentRepository.save(entity);
    }

    public Department update(java.util.UUID id, Department entity) {
        if (!departmentRepository.existsById(id)) {
            throw new RuntimeException("Department not found for id: " + id);
        }
        return departmentRepository.save(entity);
    }

    public void delete(java.util.UUID id) {
        departmentRepository.deleteById(id);
    }
}

package com.scholarsoft.backend.service;

import com.scholarsoft.backend.dto.StudentSummaryDTO;
import com.scholarsoft.backend.model.Student;
import com.scholarsoft.backend.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Page<StudentSummaryDTO> getAllPaged(Pageable pageable) {
        return studentRepository.findAll(pageable)
                .map(this::mapToSummary);
    }

    public Optional<Student> getById(UUID id) {
        return studentRepository.findById(id);
    }

    public Student create(Student entity) {
        return studentRepository.save(entity);
    }

    public Student update(UUID id, Student entity) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found for id: " + id);
        }
        entity.setId(id);
        return studentRepository.save(entity);
    }

    public void delete(UUID id) {
        studentRepository.deleteById(id);
    }

    private StudentSummaryDTO mapToSummary(Student s) {
        return new StudentSummaryDTO(
            s.getId(),
            s.getStudentId(),
            s.getFirstName(),
            s.getLastName(),
            s.getDepartment() != null ? s.getDepartment().getName() : "N/A",
            s.getAvatar(),
            3.8 // Placeholder GPA Logic
        );
    }
}

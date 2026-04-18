package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.model.Student;
import com.scholarsoft.backend.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/parents")
@CrossOrigin(origins = "*")
public class ParentController {

    private final StudentRepository studentRepository;

    public ParentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/{parentId}/children")
    public List<Student> getChildren(@PathVariable java.util.UUID parentId) {
        return studentRepository.findByParentUserId(parentId);
    }
}

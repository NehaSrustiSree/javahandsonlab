package com.handsonlab.monolith.controller;

import com.handsonlab.monolith.model.Student;
import com.handsonlab.monolith.service.AcademicRegistry;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final AcademicRegistry registry;

    public StudentController(AcademicRegistry registry) {
        this.registry = registry;
    }

    @GetMapping
    public List<Student> findAll() {
        return registry.students();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@RequestBody StudentRequest request) {
        return registry.createStudent(request.studentName(), request.email(), request.departmentId());
    }
}

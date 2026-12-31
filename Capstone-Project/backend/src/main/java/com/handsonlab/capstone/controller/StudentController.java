package com.handsonlab.capstone.controller;

import com.handsonlab.capstone.dto.StudentRequest;
import com.handsonlab.capstone.dto.StudentResponse;
import com.handsonlab.capstone.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService students;

    public StudentController(StudentService students) {
        this.students = students;
    }

    @GetMapping
    @Operation(summary = "List students")
    public List<StudentResponse> findAll() {
        return students.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a student by ID")
    public StudentResponse findById(@PathVariable long id) {
        return students.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Register a student")
    public StudentResponse create(@Valid @RequestBody StudentRequest request) {
        return students.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a student")
    public StudentResponse update(@PathVariable long id, @Valid @RequestBody StudentRequest request) {
        return students.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a student")
    public void delete(@PathVariable long id) {
        students.delete(id);
    }
}

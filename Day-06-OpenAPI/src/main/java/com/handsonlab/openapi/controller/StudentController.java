package com.handsonlab.openapi.controller;

import com.handsonlab.openapi.exception.StudentNotFoundException;
import com.handsonlab.openapi.model.Student;
import com.handsonlab.openapi.model.StudentRequest;
import com.handsonlab.openapi.repository.StudentRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    private final StudentRepository students;

    public StudentController(StudentRepository students) {
        this.students = students;
    }

    @Operation(summary = "List students", description = "Returns all registered students.")
    @ApiResponse(responseCode = "200", description = "Students returned")
    @GetMapping
    public List<Student> findAll() {
        return students.findAll();
    }

    @Operation(summary = "Get a student by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student returned",
                    content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "404", description = "Student does not exist")
    })
    @GetMapping("/{id}")
    public Student findById(@Parameter(description = "Student ID", example = "1") @PathVariable long id) {
        return students.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Operation(summary = "Register a student")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Student created",
                    content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PostMapping
    public ResponseEntity<Student> create(@RequestBody StudentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(students.save(request));
    }

    @Operation(summary = "Replace a student's details")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student updated",
                    content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "404", description = "Student does not exist")
    })
    @PutMapping("/{id}")
    public Student update(@PathVariable long id, @RequestBody StudentRequest request) {
        return students.update(id, request).orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Operation(summary = "Delete a student")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Student deleted"),
            @ApiResponse(responseCode = "404", description = "Student does not exist")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        if (!students.delete(id)) {
            throw new StudentNotFoundException(id);
        }
    }
}

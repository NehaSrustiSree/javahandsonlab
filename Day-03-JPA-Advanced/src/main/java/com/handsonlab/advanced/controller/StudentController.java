package com.handsonlab.advanced.controller;

import com.handsonlab.advanced.dto.StudentRequest;
import com.handsonlab.advanced.dto.StudentResponse;
import com.handsonlab.advanced.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/students")
public class StudentController {

    private static final Set<String> SORT_FIELDS = Set.of("studentName", "marks");

    private final StudentService students;

    public StudentController(StudentService students) {
        this.students = students;
    }

    @GetMapping
    public Page<StudentResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "studentName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return students.findAll(pageable(page, size, sortBy, direction));
    }

    @GetMapping("/{id}")
    public StudentResponse findById(@PathVariable long id) {
        return students.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse create(@RequestBody StudentRequest request) {
        return students.create(request);
    }

    @PutMapping("/{id}")
    public StudentResponse update(@PathVariable long id, @RequestBody StudentRequest request) {
        return students.update(id, request);
    }

    @GetMapping("/search/department")
    public Page<StudentResponse> findByDepartment(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "studentName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return students.findByDepartment(name, pageable(page, size, sortBy, direction));
    }

    @GetMapping("/search/department-and-marks")
    public List<StudentResponse> findByDepartmentAndMinimumMarks(
            @RequestParam String name,
            @RequestParam double minimumMarks
    ) {
        return students.findByDepartmentAndMinimumMarks(name, minimumMarks);
    }

    @GetMapping("/search/course")
    public List<StudentResponse> findByCourseName(@RequestParam String name) {
        return students.findByCourseName(name);
    }

    private Pageable pageable(int page, int size, String sortBy, String direction) {
        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Page must be non-negative and size must be 1-100");
        }
        if (!SORT_FIELDS.contains(sortBy)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sort by studentName or marks");
        }
        Sort.Direction sortDirection;
        try {
            sortDirection = Sort.Direction.fromString(direction);
        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Direction must be asc or desc");
        }
        return PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
    }
}

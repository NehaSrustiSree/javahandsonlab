package com.handsonlab.monolith.controller;

import com.handsonlab.monolith.model.Department;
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
@RequestMapping("/departments")
public class DepartmentController {
    private final AcademicRegistry registry;

    public DepartmentController(AcademicRegistry registry) {
        this.registry = registry;
    }

    @GetMapping
    public List<Department> findAll() {
        return registry.departments();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Department create(@RequestBody NameRequest request) {
        return registry.createDepartment(request.name());
    }
}

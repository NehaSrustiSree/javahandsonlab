package com.handsonlab.monolith.controller;

import com.handsonlab.monolith.model.Course;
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
@RequestMapping("/courses")
public class CourseController {
    private final AcademicRegistry registry;

    public CourseController(AcademicRegistry registry) {
        this.registry = registry;
    }

    @GetMapping
    public List<Course> findAll() {
        return registry.courses();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Course create(@RequestBody NameRequest request) {
        return registry.createCourse(request.name());
    }
}

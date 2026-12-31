package com.handsonlab.monolith.controller;

import com.handsonlab.monolith.model.Mark;
import com.handsonlab.monolith.service.AcademicRegistry;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/marks")
public class MarksController {
    private final AcademicRegistry registry;

    public MarksController(AcademicRegistry registry) {
        this.registry = registry;
    }

    @GetMapping
    public List<Mark> findAll(@RequestParam(required = false) Long studentId) {
        return registry.marks(studentId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mark create(@RequestBody MarkRequest request) {
        return registry.createMark(request.studentId(), request.courseId(), request.score());
    }
}

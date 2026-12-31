package com.handsonlab.discovery.course;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class CourseController {
    @GetMapping("/courses/{id}")
    public Course findById(@PathVariable long id) {
        if (id < 1) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
        }
        return new Course(id, "Spring Cloud Fundamentals");
    }

    public record Course(long courseId, String courseName) {
    }
}

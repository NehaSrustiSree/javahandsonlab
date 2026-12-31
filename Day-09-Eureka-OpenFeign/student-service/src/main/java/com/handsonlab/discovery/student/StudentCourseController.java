package com.handsonlab.discovery.student;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentCourseController {
    private final CourseClient courses;

    public StudentCourseController(CourseClient courses) {
        this.courses = courses;
    }

    @GetMapping("/students/{studentId}/courses/{courseId}")
    public StudentCourse getStudentCourse(
            @PathVariable long studentId,
            @PathVariable long courseId
    ) {
        return new StudentCourse(studentId, courses.findById(courseId));
    }

    public record StudentCourse(long studentId, CourseResponse course) {
    }
}

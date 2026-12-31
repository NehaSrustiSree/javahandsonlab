package com.handsonlab.resilience;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
    private final CourseLookupService courses;

    public CourseController(CourseLookupService courses) {
        this.courses = courses;
    }

    @GetMapping("/students/{studentId}/courses/{courseId}")
    public StudentCourse findStudentCourse(@PathVariable long studentId, @PathVariable long courseId) {
        return new StudentCourse(studentId, courses.findCourse(courseId));
    }

    public record StudentCourse(long studentId, CourseResponse course) {
    }
}

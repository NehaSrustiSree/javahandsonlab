package com.handsonlab.resilience;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class CourseLookupService {

    private final CourseClient courses;

    public CourseLookupService(CourseClient courses) {
        this.courses = courses;
    }

    @CircuitBreaker(name = "courseService", fallbackMethod = "courseFallback")
    public CourseResponse findCourse(long id) {
        CourseResponse response = courses.findById(id);
        return new CourseResponse(response.courseId(), response.courseName(), false);
    }

    public CourseResponse courseFallback(long id, Throwable cause) {
        return new CourseResponse(id, "Course service is temporarily unavailable", true);
    }
}

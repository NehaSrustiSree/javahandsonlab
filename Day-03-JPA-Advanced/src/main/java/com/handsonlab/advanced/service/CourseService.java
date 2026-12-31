package com.handsonlab.advanced.service;

import com.handsonlab.advanced.dto.CourseRequest;
import com.handsonlab.advanced.dto.CourseResponse;
import com.handsonlab.advanced.model.Course;
import com.handsonlab.advanced.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courses;

    public CourseService(CourseRepository courses) {
        this.courses = courses;
    }

    @Transactional
    public CourseResponse create(CourseRequest request) {
        Course course = courses.save(new Course(request.courseName()));
        return toResponse(course);
    }

    @Transactional(readOnly = true)
    public List<CourseResponse> findAll() {
        return courses.findAllByOrderByCourseNameAsc().stream()
                .map(CourseService::toResponse)
                .toList();
    }

    private static CourseResponse toResponse(Course course) {
        return new CourseResponse(course.getCourseId(), course.getCourseName());
    }
}

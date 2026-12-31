package com.handsonlab.advanced.repository;

import com.handsonlab.advanced.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findAllByOrderByCourseNameAsc();
}

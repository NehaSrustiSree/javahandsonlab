package com.handsonlab.courseservice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseRepository courses;
    public CourseController(CourseRepository courses) { this.courses = courses; }
    @GetMapping public List<Course> findAll() { return courses.findAll(); }
    @GetMapping("/{id}") public Course findById(@PathVariable long id) {
        return courses.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Course create(@RequestBody Course course) { return courses.save(course); }
    @PutMapping("/{id}") public Course update(@PathVariable long id, @RequestBody Course input) {
        Course existing = findById(id);
        existing.setCourseName(input.getCourseName());
        existing.setDepartment(input.getDepartment());
        return courses.save(existing);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) { courses.delete(findById(id)); }
}

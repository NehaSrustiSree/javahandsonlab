package com.handsonlab.studentservice;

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
@RequestMapping("/students")
public class StudentController {
    private final StudentRepository students;
    public StudentController(StudentRepository students) { this.students = students; }
    @GetMapping public List<Student> findAll() { return students.findAll(); }
    @GetMapping("/{id}") public Student findById(@PathVariable long id) {
        return students.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Student create(@RequestBody Student student) { return students.save(student); }
    @PutMapping("/{id}") public Student update(@PathVariable long id, @RequestBody Student input) {
        Student existing = findById(id);
        existing.setStudentName(input.getStudentName());
        existing.setEmail(input.getEmail());
        existing.setDepartment(input.getDepartment());
        return students.save(existing);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) { students.delete(findById(id)); }
}

package com.handsonlab.jpa.controller;

import com.handsonlab.jpa.model.Student;
import com.handsonlab.jpa.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository students;

    public StudentController(StudentRepository students) {
        this.students = students;
    }

    @GetMapping
    public List<Student> findAll() {
        return students.findAll();
    }

    @GetMapping("/{id}")
    public Student findById(@PathVariable long id) {
        return students.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@RequestBody Student student) {
        return students.save(student);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable long id, @RequestBody Student input) {
        Student student = findById(id);
        student.setStudentName(input.getStudentName());
        student.setDepartment(input.getDepartment());
        student.setEmail(input.getEmail());
        student.setMarks(input.getMarks());
        return students.save(student);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        if (!students.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
        }
        students.deleteById(id);
    }

    @GetMapping("/search/department")
    public List<Student> findByDepartment(@RequestParam String value) {
        return students.findByDepartment(value);
    }

    @GetMapping("/search/name")
    public List<Student> findByStudentName(@RequestParam String value) {
        return students.findByStudentName(value);
    }

    @GetMapping("/search/marks")
    public List<Student> findByMarksGreaterThan(@RequestParam double greaterThan) {
        return students.findByMarksGreaterThan(greaterThan);
    }
}

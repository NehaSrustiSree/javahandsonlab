package com.handsonlab.testing.service;

import com.handsonlab.testing.exception.StudentNotFoundException;
import com.handsonlab.testing.model.Student;
import com.handsonlab.testing.model.StudentRequest;
import com.handsonlab.testing.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository students;

    public StudentService(StudentRepository students) {
        this.students = students;
    }

    public Student create(StudentRequest request) {
        return students.save(new Student(null, request.studentName(), request.department(), request.email(), request.marks()));
    }

    public Student findById(long id) {
        return students.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public List<Student> findAll() {
        return students.findAll();
    }

    public void delete(long id) {
        if (!students.deleteById(id)) {
            throw new StudentNotFoundException(id);
        }
    }
}

package com.handsonlab.validation.service;

import com.handsonlab.validation.exception.DuplicateStudentException;
import com.handsonlab.validation.exception.InvalidMarksException;
import com.handsonlab.validation.exception.StudentNotFoundException;
import com.handsonlab.validation.model.Student;
import com.handsonlab.validation.model.StudentRequest;
import com.handsonlab.validation.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository students;

    public StudentService(StudentRepository students) {
        this.students = students;
    }

    public List<Student> findAll() {
        return students.findAll();
    }

    public Student findById(long id) {
        return students.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student create(StudentRequest request) {
        validateMarks(request.marks());
        if (students.findByEmail(request.email()).isPresent()) {
            throw new DuplicateStudentException(request.email());
        }
        return students.save(toStudent(null, request));
    }

    public Student update(long id, StudentRequest request) {
        validateMarks(request.marks());
        Student current = findById(id);
        students.findByEmail(request.email())
                .filter(existing -> !existing.studentId().equals(current.studentId()))
                .ifPresent(existing -> { throw new DuplicateStudentException(request.email()); });
        return students.save(toStudent(id, request));
    }

    public void delete(long id) {
        if (!students.deleteById(id)) {
            throw new StudentNotFoundException(id);
        }
    }

    private void validateMarks(double marks) {
        if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
            throw new InvalidMarksException();
        }
    }

    private Student toStudent(Long id, StudentRequest request) {
        return new Student(id, request.studentName(), request.department(), request.email(), request.marks());
    }
}

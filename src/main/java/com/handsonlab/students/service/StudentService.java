package com.handsonlab.students.service;

import com.handsonlab.students.exception.StudentNotFoundException;
import com.handsonlab.students.model.Student;
import com.handsonlab.students.model.StudentRequest;
import com.handsonlab.students.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student findById(long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student create(StudentRequest request) {
        return studentRepository.save(request);
    }

    public Student update(long id, StudentRequest request) {
        return studentRepository.update(id, request)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public void delete(long id) {
        if (!studentRepository.deleteById(id)) {
            throw new StudentNotFoundException(id);
        }
    }
}

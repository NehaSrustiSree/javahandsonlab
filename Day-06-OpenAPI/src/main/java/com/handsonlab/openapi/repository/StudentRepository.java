package com.handsonlab.openapi.repository;

import com.handsonlab.openapi.model.Student;
import com.handsonlab.openapi.model.StudentRequest;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepository {

    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong();

    public List<Student> findAll() {
        return students.values().stream().sorted(Comparator.comparing(Student::studentId)).toList();
    }

    public Optional<Student> findById(long id) {
        return Optional.ofNullable(students.get(id));
    }

    public Student save(StudentRequest request) {
        long id = ids.incrementAndGet();
        Student student = new Student(id, request.studentName(), request.department(), request.email(), request.marks());
        students.put(id, student);
        return student;
    }

    public Optional<Student> update(long id, StudentRequest request) {
        return Optional.ofNullable(students.computeIfPresent(id, (key, existing) ->
                new Student(key, request.studentName(), request.department(), request.email(), request.marks())));
    }

    public boolean delete(long id) {
        return students.remove(id) != null;
    }
}

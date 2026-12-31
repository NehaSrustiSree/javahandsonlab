package com.handsonlab.students.repository;

import com.handsonlab.students.model.Student;
import com.handsonlab.students.model.StudentRequest;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepository {

    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Student> findAll() {
        return students.values().stream()
                .sorted(Comparator.comparing(Student::studentId))
                .toList();
    }

    public Optional<Student> findById(long id) {
        return Optional.ofNullable(students.get(id));
    }

    public Student save(StudentRequest request) {
        long id = nextId.getAndIncrement();
        Student student = toStudent(id, request);
        students.put(id, student);
        return student;
    }

    public Optional<Student> update(long id, StudentRequest request) {
        return Optional.ofNullable(students.computeIfPresent(id, (studentId, existing) -> toStudent(studentId, request)));
    }

    public boolean deleteById(long id) {
        return students.remove(id) != null;
    }

    private Student toStudent(long id, StudentRequest request) {
        return new Student(id, request.studentName(), request.department(), request.email(), request.marks());
    }
}

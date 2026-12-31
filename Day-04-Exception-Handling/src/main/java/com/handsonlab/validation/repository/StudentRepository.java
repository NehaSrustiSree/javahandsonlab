package com.handsonlab.validation.repository;

import com.handsonlab.validation.model.Student;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepository {

    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong();

    public List<Student> findAll() {
        return students.values().stream().sorted((left, right) -> left.studentId().compareTo(right.studentId())).toList();
    }

    public Optional<Student> findById(long id) {
        return Optional.ofNullable(students.get(id));
    }

    public Optional<Student> findByEmail(String email) {
        return students.values().stream().filter(student -> student.email().equalsIgnoreCase(email)).findFirst();
    }

    public Student save(Student student) {
        long id = student.studentId() == null ? ids.incrementAndGet() : student.studentId();
        Student saved = new Student(id, student.studentName(), student.department(), student.email(), student.marks());
        students.put(id, saved);
        return saved;
    }

    public boolean deleteById(long id) {
        return students.remove(id) != null;
    }
}

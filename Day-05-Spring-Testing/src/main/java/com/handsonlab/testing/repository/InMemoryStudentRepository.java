package com.handsonlab.testing.repository;

import com.handsonlab.testing.model.Student;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong();

    @Override
    public Student save(Student student) {
        long id = student.studentId() == null ? ids.incrementAndGet() : student.studentId();
        Student saved = new Student(id, student.studentName(), student.department(), student.email(), student.marks());
        students.put(id, saved);
        return saved;
    }

    @Override
    public Optional<Student> findById(long id) {
        return Optional.ofNullable(students.get(id));
    }

    @Override
    public List<Student> findAll() {
        return students.values().stream().sorted(Comparator.comparing(Student::studentId)).toList();
    }

    @Override
    public boolean deleteById(long id) {
        return students.remove(id) != null;
    }
}

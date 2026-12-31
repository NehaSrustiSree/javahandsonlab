package com.handsonlab.testing.repository;

import com.handsonlab.testing.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    Student save(Student student);

    Optional<Student> findById(long id);

    List<Student> findAll();

    boolean deleteById(long id);
}

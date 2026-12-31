package com.handsonlab.advanced.repository;

import com.handsonlab.advanced.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Page<Student> findByDepartmentDepartmentNameIgnoreCase(String departmentName, Pageable pageable);

    @Query("""
            select s from Student s
            where lower(s.department.departmentName) = lower(:departmentName)
              and s.marks >= :minimumMarks
            """)
    List<Student> findByDepartmentAndMinimumMarks(
            @Param("departmentName") String departmentName,
            @Param("minimumMarks") double minimumMarks
    );

    @Query("""
            select distinct s from Student s
            join s.courses c
            where lower(c.courseName) = lower(:courseName)
            """)
    List<Student> findByCourseName(@Param("courseName") String courseName);
}

package com.handsonlab.capstone.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    @Column(nullable = false)
    private String studentName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private double marks;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    protected Student() {
    }

    public Student(String studentName, String email, double marks, Department department) {
        this.studentName = studentName;
        this.email = email;
        this.marks = marks;
        this.department = department;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getEmail() {
        return email;
    }

    public double getMarks() {
        return marks;
    }

    public Department getDepartment() {
        return department;
    }

    public void update(String studentName, String email, double marks, Department department) {
        this.studentName = studentName;
        this.email = email;
        this.marks = marks;
        this.department = department;
    }
}

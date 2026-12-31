package com.handsonlab.students.model;

public record Student(
        Long studentId,
        String studentName,
        String department,
        String email,
        double marks
) {
}

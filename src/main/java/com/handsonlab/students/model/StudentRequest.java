package com.handsonlab.students.model;

public record StudentRequest(
        String studentName,
        String department,
        String email,
        double marks
) {
}

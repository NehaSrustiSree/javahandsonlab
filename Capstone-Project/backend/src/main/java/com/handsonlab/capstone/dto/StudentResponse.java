package com.handsonlab.capstone.dto;

public record StudentResponse(Long studentId, String studentName, String email, double marks, String department) {
}

package com.handsonlab.openapi.model;

public record StudentRequest(String studentName, String department, String email, double marks) {
}

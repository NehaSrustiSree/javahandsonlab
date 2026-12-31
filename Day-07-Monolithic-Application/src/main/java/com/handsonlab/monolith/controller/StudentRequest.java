package com.handsonlab.monolith.controller;

public record StudentRequest(String studentName, String email, Long departmentId) {
}

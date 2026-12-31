package com.handsonlab.validation.model;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record StudentRequest(
        @NotBlank(message = "Student name is required") String studentName,
        @NotBlank(message = "Department is required") String department,
        @NotBlank(message = "Email is required") @Email(message = "Email must be valid") String email,
        @DecimalMin(value = "0.0", message = "Marks must be between 0 and 100")
        @DecimalMax(value = "100.0", message = "Marks must be between 0 and 100") double marks
) {
}

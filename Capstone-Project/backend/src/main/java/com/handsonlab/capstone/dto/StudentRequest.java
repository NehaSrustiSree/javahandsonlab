package com.handsonlab.capstone.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StudentRequest(
        @NotBlank String studentName,
        @NotBlank @Email String email,
        @DecimalMin("0.0") @DecimalMax("100.0") double marks,
        @NotNull Long departmentId
) {
}

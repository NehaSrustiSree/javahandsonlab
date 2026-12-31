package com.handsonlab.advanced.dto;

import java.util.Set;

public record StudentRequest(
        String studentName,
        String email,
        double marks,
        Long departmentId,
        AddressRequest address,
        Set<Long> courseIds
) {
}

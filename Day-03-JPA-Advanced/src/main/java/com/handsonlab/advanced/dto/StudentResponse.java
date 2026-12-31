package com.handsonlab.advanced.dto;

import java.util.List;

public record StudentResponse(
        Long studentId,
        String studentName,
        String email,
        double marks,
        String department,
        AddressResponse address,
        List<String> courses
) {
    public record AddressResponse(String street, String city, String state, String postalCode) {
    }
}

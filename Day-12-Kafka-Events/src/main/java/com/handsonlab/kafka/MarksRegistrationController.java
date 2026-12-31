package com.handsonlab.kafka;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/marks/registrations")
public class MarksRegistrationController {

    private final MarksRegistrationHandler registrations;

    public MarksRegistrationController(MarksRegistrationHandler registrations) {
        this.registrations = registrations;
    }

    @GetMapping
    public List<StudentRegisteredEvent> findAll() {
        return registrations.registrations();
    }
}

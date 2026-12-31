package com.handsonlab.kafka;

public interface StudentRegistrationHandler {
    void handle(StudentRegisteredEvent event);
}

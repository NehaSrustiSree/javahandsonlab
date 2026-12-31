package com.handsonlab.resilience;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
class CircuitBreakerIntegrationTest {

    @Autowired private CourseLookupService courseLookup;
    @Autowired private CircuitBreakerRegistry circuitBreakers;
    @MockBean private CourseClient courses;

    @Test
    void opensAfterFailureAndReturnsFallback() {
        when(courses.findById(5)).thenThrow(new IllegalStateException("Course service is down"));

        CourseResponse response = courseLookup.findCourse(5);

        assertTrue(response.fallback());
        assertEquals(5, response.courseId());
        assertEquals(io.github.resilience4j.circuitbreaker.CircuitBreaker.State.OPEN,
                circuitBreakers.circuitBreaker("courseService").getState());
    }
}

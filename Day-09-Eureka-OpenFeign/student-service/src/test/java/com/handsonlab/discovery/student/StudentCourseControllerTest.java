package com.handsonlab.discovery.student;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = "eureka.client.enabled=false")
class StudentCourseControllerTest {
    @Autowired private MockMvc mockMvc;
    @MockBean private CourseClient courses;

    @Test void returnsCourseDataFromTheFeignClient() throws Exception {
        when(courses.findById(3)).thenReturn(new CourseResponse(3, "Spring Cloud"));
        mockMvc.perform(get("/students/7/courses/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value(7))
                .andExpect(jsonPath("$.course.courseName").value("Spring Cloud"));
    }
}

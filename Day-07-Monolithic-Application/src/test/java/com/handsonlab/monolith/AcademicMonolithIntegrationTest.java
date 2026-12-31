package com.handsonlab.monolith;

import com.handsonlab.monolith.service.AcademicRegistry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AcademicMonolithIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AcademicRegistry registry;

    @Test
    void modulesShareOneApplicationAndMarksDependOnStudentAndCourse() throws Exception {
        var department = registry.createDepartment("Computer Science");
        var course = registry.createCourse("Spring");

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentName":"Asha Rao","email":"asha@example.com","departmentId":%d}
                                """.formatted(department.departmentId())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.studentName", is("Asha Rao")));

        long studentId = registry.students().get(0).studentId();
        mockMvc.perform(post("/marks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentId":%d,"courseId":%d,"score":92.0}
                                """.formatted(studentId, course.courseId())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.score", is(92.0)));

        mockMvc.perform(get("/marks").param("studentId", String.valueOf(studentId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", is(1)));
    }
}

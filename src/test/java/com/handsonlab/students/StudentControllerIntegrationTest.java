package com.handsonlab.students;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void supportsStudentCrudAndReturnsNotFoundForMissingStudent() throws Exception {
        String newStudent = """
                {
                  "studentName": "Asha Rao",
                  "department": "Computer Science",
                  "email": "asha@example.com",
                  "marks": 91.5
                }
                """;

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newStudent))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.studentId", is(1)))
                .andExpect(jsonPath("$.studentName", is("Asha Rao")));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", is(1)));

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.department", is("Computer Science")));

        String updatedStudent = """
                {
                  "studentName": "Asha Rao",
                  "department": "Information Technology",
                  "email": "asha@example.com",
                  "marks": 94.0
                }
                """;

        mockMvc.perform(put("/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedStudent))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.department", is("Information Technology")))
                .andExpect(jsonPath("$.marks", is(94.0)));

        mockMvc.perform(delete("/students/1"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title", is("Student not found")));
    }
}

package com.handsonlab.jpa;

import com.handsonlab.jpa.model.Student;
import com.handsonlab.jpa.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class StudentJpaIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository students;

    @BeforeEach
    void clearStudents() {
        students.deleteAll();
    }

    @Test
    void persistsStudentsAndSupportsDerivedQueriesAndCrudEndpoints() throws Exception {
        students.save(new Student("Asha Rao", "Computer Science", "asha@example.com", 91.5));
        students.save(new Student("Ben Li", "Computer Science", "ben@example.com", 72.0));
        students.save(new Student("Cara Das", "Mathematics", "cara@example.com", 88.0));

        org.junit.jupiter.api.Assertions.assertEquals(2, students.findByDepartment("Computer Science").size());
        org.junit.jupiter.api.Assertions.assertEquals(1, students.findByStudentName("Asha Rao").size());
        org.junit.jupiter.api.Assertions.assertEquals(2, students.findByMarksGreaterThan(80).size());

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));

        long ashaId = students.findByStudentName("Asha Rao").get(0).getStudentId();
        mockMvc.perform(get("/students/{id}", ashaId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentName", is("Asha Rao")));

        mockMvc.perform(put("/students/{id}", ashaId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "studentName": "Asha Rao",
                                  "department": "Data Science",
                                  "email": "asha@example.com",
                                  "marks": 96.0
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.department", is("Data Science")))
                .andExpect(jsonPath("$.marks", is(96.0)));

        mockMvc.perform(get("/students/search/department").param("value", "Mathematics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].studentName", is("Cara Das")));

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "studentName": "Dev Shah",
                                  "department": "Physics",
                                  "email": "dev@example.com",
                                  "marks": 84.0
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.studentId").exists());

        long id = students.findByStudentName("Dev Shah").get(0).getStudentId();
        mockMvc.perform(delete("/students/{id}", id))
                .andExpect(status().isNoContent());
        org.junit.jupiter.api.Assertions.assertFalse(students.existsById(id));
    }
}

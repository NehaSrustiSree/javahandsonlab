package com.handsonlab.capstone;

import com.handsonlab.capstone.repository.DepartmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class StudentApiSecurityIntegrationTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private DepartmentRepository departments;

    @BeforeEach
    void clearDepartments() {
        departments.deleteAll();
    }

    @Test
    void requiresJwtAndEnforcesStudentAndAdminRoles() throws Exception {
        mockMvc.perform(get("/students"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(post("/departments")
                        .with(jwt().authorities(new SimpleGrantedAuthority("ROLE_ADMIN")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"departmentName":"Computer Science"}
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/students")
                        .with(jwt().authorities(new SimpleGrantedAuthority("ROLE_ADMIN")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentName":"Asha Rao","email":"asha@example.com","marks":91,"departmentId":1}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.department", is("Computer Science")));

        mockMvc.perform(post("/students")
                        .with(jwt().authorities(new SimpleGrantedAuthority("ROLE_STUDENT")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentName":"Ben Li","email":"ben@example.com","marks":81,"departmentId":1}
                                """))
                .andExpect(status().isForbidden());

        mockMvc.perform(get("/students").with(jwt().authorities(
                        new SimpleGrantedAuthority("ROLE_STUDENT"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentName", is("Asha Rao")));
    }
}

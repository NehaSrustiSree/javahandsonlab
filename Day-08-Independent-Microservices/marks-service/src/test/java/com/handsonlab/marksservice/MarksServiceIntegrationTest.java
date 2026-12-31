package com.handsonlab.marksservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class MarksServiceIntegrationTest {
    @Autowired private MockMvc mockMvc;
    @Test void createsAndListsMarks() throws Exception {
        mockMvc.perform(post("/marks").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentId":1,"courseId":2,"score":88.5}
                                """))
                .andExpect(status().isCreated());
        mockMvc.perform(get("/marks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].score", is(88.5)));
    }
}

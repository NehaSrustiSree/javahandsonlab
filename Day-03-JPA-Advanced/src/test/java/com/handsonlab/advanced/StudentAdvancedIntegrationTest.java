package com.handsonlab.advanced;

import com.handsonlab.advanced.model.Course;
import com.handsonlab.advanced.model.Department;
import com.handsonlab.advanced.repository.CourseRepository;
import com.handsonlab.advanced.repository.DepartmentRepository;
import com.handsonlab.advanced.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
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
class StudentAdvancedIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository students;

    @Autowired
    private DepartmentRepository departments;

    @Autowired
    private CourseRepository courses;

    private Long departmentId;
    private Long courseId;

    @BeforeEach
    void setUp() {
        students.deleteAll();
        courses.deleteAll();
        departments.deleteAll();
        departmentId = departments.save(new Department("Computer Science")).getDepartmentId();
        courseId = courses.save(new Course("Spring Data JPA")).getCourseId();
    }

    @Test
    void persistsRelationshipsAndSupportsPageSortDepartmentAndJpqlSearches() throws Exception {
        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(studentJson("Asha Rao", "asha@example.com", 94.0, courseId)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.department", is("Computer Science")))
                .andExpect(jsonPath("$.address.city", is("Pune")))
                .andExpect(jsonPath("$.courses[0]", is("Spring Data JPA")));

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(studentJson("Ben Li", "ben@example.com", 81.0, null)))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/students")
                        .param("page", "0")
                        .param("size", "10")
                        .param("sortBy", "studentName")
                        .param("direction", "asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].studentName", is("Asha Rao")))
                .andExpect(jsonPath("$.content[1].studentName", is("Ben Li")));

        mockMvc.perform(get("/students")
                        .param("page", "0")
                        .param("size", "1")
                        .param("sortBy", "marks")
                        .param("direction", "desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()", is(1)))
                .andExpect(jsonPath("$.content[0].studentName", is("Asha Rao")))
                .andExpect(jsonPath("$.totalElements", is(2)));

        mockMvc.perform(get("/students")
                        .param("page", "1")
                        .param("size", "1")
                        .param("sortBy", "marks")
                        .param("direction", "desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].studentName", is("Ben Li")));

        mockMvc.perform(get("/students/search/department")
                        .param("name", "computer science")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements", is(2)));

        mockMvc.perform(get("/students/search/department-and-marks")
                        .param("name", "Computer Science")
                        .param("minimumMarks", "90"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", is(1)))
                .andExpect(jsonPath("$[0].studentName", is("Asha Rao")));

        mockMvc.perform(get("/students/search/course").param("name", "spring data jpa"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", is(1)))
                .andExpect(jsonPath("$[0].studentName", is("Asha Rao")));
    }

    @Test
    void rejectsUnsupportedSortFieldsAndOversizedPages() throws Exception {
        mockMvc.perform(get("/students").param("sortBy", "email"))
                .andExpect(status().isBadRequest());

        mockMvc.perform(get("/students").param("size", "101"))
                .andExpect(status().isBadRequest());
    }

    private String studentJson(String name, String email, double marks, Long associatedCourseId) {
        String courseIds = associatedCourseId == null ? "[]" : "[" + associatedCourseId + "]";
        return """
                {
                  "studentName": "%s",
                  "email": "%s",
                  "marks": %s,
                  "departmentId": %d,
                  "address": {
                    "street": "10 College Road",
                    "city": "Pune",
                    "state": "Maharashtra",
                    "postalCode": "411001"
                  },
                  "courseIds": %s
                }
                """.formatted(name, email, marks, departmentId, courseIds);
    }
}

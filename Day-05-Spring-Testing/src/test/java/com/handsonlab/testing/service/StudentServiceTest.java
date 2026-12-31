package com.handsonlab.testing.service;

import com.handsonlab.testing.exception.StudentNotFoundException;
import com.handsonlab.testing.model.Student;
import com.handsonlab.testing.model.StudentRequest;
import com.handsonlab.testing.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository students;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createsStudent() {
        StudentRequest request = new StudentRequest("Asha Rao", "CS", "asha@example.com", 90);
        Student saved = new Student(4L, "Asha Rao", "CS", "asha@example.com", 90);
        when(students.save(new Student(null, "Asha Rao", "CS", "asha@example.com", 90))).thenReturn(saved);

        assertEquals(saved, studentService.create(request));
        verify(students).save(new Student(null, "Asha Rao", "CS", "asha@example.com", 90));
    }

    @Test
    void retrievesStudent() {
        Student saved = new Student(4L, "Asha Rao", "CS", "asha@example.com", 90);
        when(students.findById(4L)).thenReturn(Optional.of(saved));

        assertEquals(saved, studentService.findById(4L));
    }

    @Test
    void reportsMissingStudent() {
        when(students.findById(44L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class, () -> studentService.findById(44L));
    }

    @Test
    void deletesStudent() {
        when(students.deleteById(4L)).thenReturn(true);

        studentService.delete(4L);

        verify(students).deleteById(4L);
    }
}

package com.handsonlab.monolith.service;

import com.handsonlab.monolith.model.Course;
import com.handsonlab.monolith.model.Department;
import com.handsonlab.monolith.model.Mark;
import com.handsonlab.monolith.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AcademicRegistry {

    private final ConcurrentHashMap<Long, Department> departments = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Course> courses = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Mark> marks = new ConcurrentHashMap<>();
    private final AtomicLong departmentIds = new AtomicLong();
    private final AtomicLong courseIds = new AtomicLong();
    private final AtomicLong studentIds = new AtomicLong();
    private final AtomicLong markIds = new AtomicLong();

    public Department createDepartment(String name) {
        Department department = new Department(departmentIds.incrementAndGet(), name);
        departments.put(department.departmentId(), department);
        return department;
    }

    public Course createCourse(String name) {
        Course course = new Course(courseIds.incrementAndGet(), name);
        courses.put(course.courseId(), course);
        return course;
    }

    public Student createStudent(String name, String email, long departmentId) {
        require(departments, departmentId, "Department");
        Student student = new Student(studentIds.incrementAndGet(), name, email, departmentId);
        students.put(student.studentId(), student);
        return student;
    }

    public Mark createMark(long studentId, long courseId, double score) {
        require(students, studentId, "Student");
        require(courses, courseId, "Course");
        if (!Double.isFinite(score) || score < 0 || score > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Score must be between 0 and 100");
        }
        Mark mark = new Mark(markIds.incrementAndGet(), studentId, courseId, score);
        marks.put(mark.markId(), mark);
        return mark;
    }

    public List<Department> departments() {
        return ordered(departments);
    }

    public List<Course> courses() {
        return ordered(courses);
    }

    public List<Student> students() {
        return ordered(students);
    }

    public List<Mark> marks(Long studentId) {
        return marks.values().stream()
                .filter(mark -> studentId == null || mark.studentId().equals(studentId))
                .sorted(Comparator.comparing(Mark::markId))
                .toList();
    }

    private <T> T require(ConcurrentHashMap<Long, T> values, long id, String type) {
        T value = values.get(id);
        if (value == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, type + " with id " + id + " was not found");
        }
        return value;
    }

    private <T> List<T> ordered(ConcurrentHashMap<Long, T> values) {
        return values.entrySet().stream().sorted(java.util.Map.Entry.comparingByKey())
                .map(java.util.Map.Entry::getValue).toList();
    }
}

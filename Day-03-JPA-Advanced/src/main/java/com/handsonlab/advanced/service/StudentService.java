package com.handsonlab.advanced.service;

import com.handsonlab.advanced.dto.AddressRequest;
import com.handsonlab.advanced.dto.StudentRequest;
import com.handsonlab.advanced.dto.StudentResponse;
import com.handsonlab.advanced.model.Address;
import com.handsonlab.advanced.model.Course;
import com.handsonlab.advanced.model.Department;
import com.handsonlab.advanced.model.Student;
import com.handsonlab.advanced.repository.CourseRepository;
import com.handsonlab.advanced.repository.DepartmentRepository;
import com.handsonlab.advanced.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class StudentService {

    private final StudentRepository students;
    private final DepartmentRepository departments;
    private final CourseRepository courses;

    public StudentService(
            StudentRepository students,
            DepartmentRepository departments,
            CourseRepository courses
    ) {
        this.students = students;
        this.departments = departments;
        this.courses = courses;
    }

    @Transactional(readOnly = true)
    public Page<StudentResponse> findAll(Pageable pageable) {
        return students.findAll(pageable).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public StudentResponse findById(long id) {
        return toResponse(requireStudent(id));
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        Student student = new Student(request.studentName(), request.email(), request.marks());
        applyAssociations(student, request);
        return toResponse(students.save(student));
    }

    @Transactional
    public StudentResponse update(long id, StudentRequest request) {
        Student student = requireStudent(id);
        student.setStudentName(request.studentName());
        student.setEmail(request.email());
        student.setMarks(request.marks());
        applyAssociations(student, request);
        return toResponse(students.save(student));
    }

    @Transactional(readOnly = true)
    public Page<StudentResponse> findByDepartment(String name, Pageable pageable) {
        return students.findByDepartmentDepartmentNameIgnoreCase(name, pageable).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> findByDepartmentAndMinimumMarks(String name, double minimumMarks) {
        return students.findByDepartmentAndMinimumMarks(name, minimumMarks).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> findByCourseName(String name) {
        return students.findByCourseName(name).stream()
                .map(this::toResponse)
                .toList();
    }

    private Student requireStudent(long id) {
        return students.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    private void applyAssociations(Student student, StudentRequest request) {
        if (request.departmentId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "departmentId is required");
        }
        Department department = departments.findById(request.departmentId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));
        student.setDepartment(department);

        AddressRequest address = request.address();
        student.setAddress(address == null
                ? null
                : new Address(address.street(), address.city(), address.state(), address.postalCode()));

        Set<Long> requestedCourseIds = request.courseIds() == null ? Set.of() : request.courseIds();
        if (requestedCourseIds.stream().anyMatch(courseId -> courseId == null)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "courseIds cannot contain null");
        }
        List<Course> selectedCourses = courses.findAllById(requestedCourseIds);
        if (selectedCourses.size() != requestedCourseIds.size()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "One or more courses were not found");
        }
        student.setCourses(new HashSet<>(selectedCourses));
    }

    private StudentResponse toResponse(Student student) {
        Address address = student.getAddress();
        StudentResponse.AddressResponse addressResponse = address == null
                ? null
                : new StudentResponse.AddressResponse(
                        address.getStreet(),
                        address.getCity(),
                        address.getState(),
                        address.getPostalCode()
                );
        List<String> courseNames = student.getCourses().stream()
                .map(Course::getCourseName)
                .sorted()
                .toList();
        return new StudentResponse(
                student.getStudentId(),
                student.getStudentName(),
                student.getEmail(),
                student.getMarks(),
                student.getDepartment().getDepartmentName(),
                addressResponse,
                courseNames
        );
    }
}

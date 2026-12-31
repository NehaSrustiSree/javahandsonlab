package com.handsonlab.capstone.service;

import com.handsonlab.capstone.dto.StudentRequest;
import com.handsonlab.capstone.dto.StudentResponse;
import com.handsonlab.capstone.model.Department;
import com.handsonlab.capstone.model.Student;
import com.handsonlab.capstone.repository.DepartmentRepository;
import com.handsonlab.capstone.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository students;
    private final DepartmentRepository departments;

    public StudentService(StudentRepository students, DepartmentRepository departments) {
        this.students = students;
        this.departments = departments;
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        return students.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse findById(long id) {
        return toResponse(requireStudent(id));
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        if (students.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered");
        }
        Department department = requireDepartment(request.departmentId());
        return toResponse(students.save(new Student(
                request.studentName(), request.email(), request.marks(), department)));
    }

    @Transactional
    public StudentResponse update(long id, StudentRequest request) {
        Student student = requireStudent(id);
        if (students.existsByEmail(request.email())
                && !student.getEmail().equalsIgnoreCase(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered");
        }
        student.update(request.studentName(), request.email(), request.marks(),
                requireDepartment(request.departmentId()));
        return toResponse(students.save(student));
    }

    @Transactional
    public void delete(long id) {
        students.delete(requireStudent(id));
    }

    private Student requireStudent(long id) {
        return students.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    private Department requireDepartment(long id) {
        return departments.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getStudentId(),
                student.getStudentName(),
                student.getEmail(),
                student.getMarks(),
                student.getDepartment().getDepartmentName()
        );
    }
}

package com.handsonlab.advanced.service;

import com.handsonlab.advanced.dto.DepartmentRequest;
import com.handsonlab.advanced.dto.DepartmentResponse;
import com.handsonlab.advanced.model.Department;
import com.handsonlab.advanced.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departments;

    public DepartmentService(DepartmentRepository departments) {
        this.departments = departments;
    }

    @Transactional
    public DepartmentResponse create(DepartmentRequest request) {
        Department department = departments.save(new Department(request.departmentName()));
        return toResponse(department);
    }

    @Transactional(readOnly = true)
    public List<DepartmentResponse> findAll() {
        return departments.findAllByOrderByDepartmentNameAsc().stream()
                .map(DepartmentService::toResponse)
                .toList();
    }

    private static DepartmentResponse toResponse(Department department) {
        return new DepartmentResponse(department.getDepartmentId(), department.getDepartmentName());
    }
}

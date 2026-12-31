package com.handsonlab.capstone.service;

import com.handsonlab.capstone.model.Department;
import com.handsonlab.capstone.repository.DepartmentRepository;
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
    public Department create(String name) {
        return departments.save(new Department(name));
    }

    @Transactional(readOnly = true)
    public List<Department> findAll() {
        return departments.findAll();
    }
}

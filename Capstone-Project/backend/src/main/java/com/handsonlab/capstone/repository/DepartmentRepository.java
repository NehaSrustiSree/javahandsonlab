package com.handsonlab.capstone.repository;

import com.handsonlab.capstone.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}

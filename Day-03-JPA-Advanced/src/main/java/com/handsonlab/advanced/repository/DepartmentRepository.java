package com.handsonlab.advanced.repository;

import com.handsonlab.advanced.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    List<Department> findAllByOrderByDepartmentNameAsc();
}

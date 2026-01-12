package org.example.departmentmicroservice.repository;

import org.example.departmentmicroservice.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, String> {
}


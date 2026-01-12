package org.example.departmentmicroservice.mapper;

import org.example.departmentmicroservice.dto.DepartmentRequestDTO;
import org.example.departmentmicroservice.dto.DepartmentResponseDTO;
import org.example.departmentmicroservice.model.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

    public Department toEntity(DepartmentRequestDTO dto) {
        return new Department(dto.getName());
    }

    public DepartmentResponseDTO toResponseDTO(Department department) {
        return new DepartmentResponseDTO(
                department.getId(),
                department.getName()
        );
    }
}

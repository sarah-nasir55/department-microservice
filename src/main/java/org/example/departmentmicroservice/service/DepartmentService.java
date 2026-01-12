package org.example.departmentmicroservice.service;

import lombok.RequiredArgsConstructor;
import org.example.departmentmicroservice.dto.DepartmentRequestDTO;
import org.example.departmentmicroservice.dto.DepartmentResponseDTO;
import org.example.departmentmicroservice.mapper.DepartmentMapper;
import org.example.departmentmicroservice.model.Department;
import org.example.departmentmicroservice.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor //It automatically generates a constructor for final fields
public class DepartmentService {

    private final DepartmentRepository repository;
    private final DepartmentMapper mapper;

    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO dto) {
        Department department = mapper.toEntity(dto);
        Department saved = repository.save(department);
        return mapper.toResponseDTO(saved);
    }

    public DepartmentResponseDTO getDepartmentById(Long id) {
        Department department = repository.findById(String.valueOf(id))
                .orElseThrow(() -> new RuntimeException("Department not found"));
        return mapper.toResponseDTO(department);
    }
}

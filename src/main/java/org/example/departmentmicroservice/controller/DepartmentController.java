package org.example.departmentmicroservice.controller;

import org.example.departmentmicroservice.service.DepartmentService;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import org.example.departmentmicroservice.dto.DepartmentRequestDTO;
import org.example.departmentmicroservice.dto.DepartmentResponseDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService service;

    @PostMapping
    public DepartmentResponseDTO create(@RequestBody DepartmentRequestDTO dto) {
        return service.createDepartment(dto);
    }

    @GetMapping("/{id}")
    public DepartmentResponseDTO getById(@PathVariable Long id) {
        return service.getDepartmentById(id);
    }

}
package org.example.departmentmicroservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class DepartmentResponseDTO {
    private Long id;
    private String name;
}

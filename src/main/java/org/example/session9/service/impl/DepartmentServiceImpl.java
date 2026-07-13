package org.example.session9.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.session9.dto.DepartmentDTO;
import org.example.session9.entity.Department;
import org.example.session9.repository.DepartmentRepository;
import org.example.session9.service.DepartmentService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl
        implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public Department createDepartment(DepartmentDTO dto) {

        Department department = Department.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();

        return departmentRepository.save(department);
    }
}
package org.example.session9.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.session9.dto.EmployeeCreateDTO;
import org.example.session9.entity.Department;
import org.example.session9.entity.Employee;
import org.example.session9.repository.DepartmentRepository;
import org.example.session9.repository.EmployeeRepository;
import org.example.session9.service.EmployeeService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl
        implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public Employee createEmployee(EmployeeCreateDTO dto) {

        Department department =
                departmentRepository.findById(dto.getDepartmentId())
                        .orElseThrow(() ->
                                new RuntimeException("Không tìm thấy phòng ban"));

        Employee employee = Employee.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .salary(dto.getSalary())
                .department(department)
                .build();

        return employeeRepository.save(employee);
    }
}
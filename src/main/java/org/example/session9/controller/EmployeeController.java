package org.example.session9.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session9.dto.ApiResponse;
import org.example.session9.dto.EmployeeCreateDTO;
import org.example.session9.entity.Employee;
import org.example.session9.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(
            @Valid @RequestBody EmployeeCreateDTO dto
    ) {

        Employee employee =
                employeeService.createEmployee(dto);

        ApiResponse<Employee> response =
                new ApiResponse<>(
                        "SUCCESS",
                        "Thêm nhân viên thành công",
                        employee
                );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
}
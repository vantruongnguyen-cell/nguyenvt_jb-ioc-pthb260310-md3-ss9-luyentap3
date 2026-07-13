package org.example.session9.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session9.dto.ApiResponse;
import org.example.session9.dto.DepartmentDTO;
import org.example.session9.entity.Department;
import org.example.session9.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Department>> createDepartment(
            @Valid @RequestBody DepartmentDTO dto
    ) {

        Department department =
                departmentService.createDepartment(dto);

        ApiResponse<Department> response =
                new ApiResponse<>(
                        "SUCCESS",
                        "Tạo phòng ban thành công",
                        department
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
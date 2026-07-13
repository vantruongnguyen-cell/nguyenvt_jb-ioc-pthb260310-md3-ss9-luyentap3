package org.example.session9.service;

import org.example.session9.dto.DepartmentDTO;
import org.example.session9.entity.Department;

public interface DepartmentService {

    Department createDepartment(DepartmentDTO dto);
}
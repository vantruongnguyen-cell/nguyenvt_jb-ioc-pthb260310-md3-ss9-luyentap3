package org.example.session9.service;

import org.example.session9.dto.EmployeeCreateDTO;
import org.example.session9.entity.Employee;

public interface EmployeeService {

    Employee createEmployee(EmployeeCreateDTO dto);
}
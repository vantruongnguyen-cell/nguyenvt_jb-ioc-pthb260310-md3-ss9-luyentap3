package org.example.session9.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DepartmentDTO {

    @NotBlank(message = "Department name must not be blank")
    @Size(min = 5, max = 50,
            message = "Department name must be between 5 and 50 characters")
    private String name;

    @Size(max = 100,
            message = "Description must not exceed 100 characters")
    private String description;
}
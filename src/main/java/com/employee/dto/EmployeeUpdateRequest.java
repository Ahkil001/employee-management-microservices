package com.employee.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmployeeUpdateRequest {

    @NotBlank(message = "First Name is required")
    private String firstName;

    private String lastName;

    private String department;

    private String designation;

    private String mobile;

    private LocalDate joiningDate;
}
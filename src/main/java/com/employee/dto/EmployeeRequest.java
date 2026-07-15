package com.employee.dto;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EmployeeRequest {

	@NotNull(message = "User Id is required")
	private UUID userId;

	@NotBlank(message = "Employee Code is required")
	private String employeeCode;

	@NotBlank(message = "First Name is required")
	private String firstName;

	private String lastName;

	private String department;

	private String designation;

	private String mobile;

	private LocalDate joiningDate;
}
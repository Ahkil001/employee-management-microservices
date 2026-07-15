package com.employee.dto;

import java.time.LocalDate;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeResponse {

	private UUID id;

	private UUID userId;

	private String employeeCode;

	private String firstName;

	private String lastName;

	private String department;

	private String designation;

	private String mobile;

	private LocalDate joiningDate;

	private String status;
}
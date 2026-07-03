package com.user.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.user.entity.EmployeeStatus;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class EmployeeResponse {

	private UUID id;
	private UUID userId;
	private String employeeCode;
	private String firstName;
	private String lastName;
	private String department;
	private String designation;
	private String phone;
	private EmployeeStatus status;
	private LocalDate joiningDate;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

}
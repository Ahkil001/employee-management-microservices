package com.user.dto;

import java.time.LocalDate;

import com.user.entity.EmployeeStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeRequest {

	private String employeeCode;
	private String firstName;
	private String lastName;
	private String department;
	private String designation;
	private String phone;
	private EmployeeStatus status;
	private LocalDate joiningDate;

}
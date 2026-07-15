package com.employee.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.common.context.UserContext;
import com.employee.dto.EmployeeResponse;
import com.employee.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/")
@RequiredArgsConstructor
public class Health {

	private final EmployeeService employeeService;

	@GetMapping("/me")
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	public ResponseEntity<EmployeeResponse> myProfile() {

		UUID userId = UserContext.getContext().getUserId();

		return ResponseEntity.ok(employeeService.getEmployeeByUserId(userId));
	}
}

package com.employee.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.common.context.UserContext;
import com.employee.dto.EmployeeRequest;
import com.employee.dto.EmployeeResponse;
import com.employee.dto.EmployeeUpdateRequest;
import com.employee.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

	private final EmployeeService employeeService;

	/**
	 * Create Employee
	 */
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest request) {

		return new ResponseEntity<>(employeeService.createEmployee(request), HttpStatus.CREATED);
	}

	/**
	 * Update Employee
	 */
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable UUID id,
			@Valid @RequestBody EmployeeUpdateRequest request) {

		return ResponseEntity.ok(employeeService.updateEmployee(id, request));
	}

	/**
	 * Activate Employee
	 */
	@PutMapping("/{id}/activate")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<EmployeeResponse> activateEmployee(@PathVariable UUID id) {

		return ResponseEntity.ok(employeeService.activateEmployee(id));
	}

	/**
	 * Deactivate Employee
	 */
	@PutMapping("/{id}/deactivate")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<EmployeeResponse> deactivateEmployee(@PathVariable UUID id) {

		return ResponseEntity.ok(employeeService.deactivateEmployee(id));
	}

	/**
	 * Get Employee By Id
	 */
	@GetMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable UUID id) {

		return ResponseEntity.ok(employeeService.getEmployeeById(id));
	}

	/**
	 * Get All Employees
	 */
	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<EmployeeResponse>> getAllEmployees() {

		return ResponseEntity.ok(employeeService.getAllEmployees());
	}

	/**
	 * Logged-in Employee Profile
	 */
	@GetMapping("/me")
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	public ResponseEntity<EmployeeResponse> myProfile() {

		UUID userId = UserContext.getContext().getUserId();

		return ResponseEntity.ok(employeeService.getEmployeeByUserId(userId));
	}

}
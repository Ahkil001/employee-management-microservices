package com.user.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.user.dto.EmployeeRequest;
import com.user.dto.EmployeeResponse;
import com.user.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

	private final EmployeeService employeeService;

	@PostMapping("/{userId}")
//	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<EmployeeResponse> createEmployee(@PathVariable UUID userId,
			@RequestBody EmployeeRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmployee(userId, request));
	}

	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable UUID id) {

		return ResponseEntity.ok(employeeService.getEmployee(id));
	}

	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<EmployeeResponse>> getAllEmployees() {

		return ResponseEntity.ok(employeeService.getAllEmployees());
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable UUID id,
			@RequestBody EmployeeRequest request) {

		return ResponseEntity.ok(employeeService.updateEmployee(id, request));
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> deleteEmployee(@PathVariable UUID id) {

		employeeService.deleteEmployee(id);

		return ResponseEntity.ok("Employee deleted successfully");
	}
}
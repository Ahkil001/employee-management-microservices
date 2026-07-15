package com.employee.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.dto.InternalEmployeeResponse;
import com.employee.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/internal/employees")
@RequiredArgsConstructor
public class InternalEmployeeController {

	private final EmployeeService employeeService;

	/**
	 * Used by Device Service (Feign)
	 */
	@GetMapping("/{id}")
	public ResponseEntity<InternalEmployeeResponse> getEmployee(@PathVariable UUID id) {

		return ResponseEntity.ok(employeeService.getInternalEmployee(id));
	}

}
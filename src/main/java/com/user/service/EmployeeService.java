package com.user.service;

import java.util.List;
import java.util.UUID;

import com.user.dto.EmployeeRequest;
import com.user.dto.EmployeeResponse;

public interface EmployeeService {

	EmployeeResponse createEmployee(EmployeeRequest request);

	EmployeeResponse updateEmployee(UUID id, EmployeeRequest request);

	EmployeeResponse getEmployee(UUID id);

	List<EmployeeResponse> getAllEmployees();

	EmployeeResponse activateEmployee(UUID id);

	EmployeeResponse deactivateEmployee(UUID id);

	EmployeeResponse createEmployee(UUID userId, EmployeeRequest request);

	void deleteEmployee(UUID id);

}
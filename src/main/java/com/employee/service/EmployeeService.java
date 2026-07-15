package com.employee.service;

import java.util.List;
import java.util.UUID;

import com.employee.dto.EmployeeRequest;
import com.employee.dto.EmployeeResponse;
import com.employee.dto.EmployeeUpdateRequest;
import com.employee.dto.InternalEmployeeResponse;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeRequest request);

    EmployeeResponse updateEmployee(UUID id, EmployeeUpdateRequest request);

    EmployeeResponse getEmployeeById(UUID id);

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse activateEmployee(UUID id);

    EmployeeResponse deactivateEmployee(UUID id);

    EmployeeResponse getEmployeeByUserId(UUID userId);

    InternalEmployeeResponse getInternalEmployee(UUID id);

}
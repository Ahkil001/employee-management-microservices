package com.user.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.user.dto.EmployeeRequest;
import com.user.dto.EmployeeResponse;
import com.user.entity.Employee;
import com.user.entity.EmployeeStatus;
import com.user.repo.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;

	@Override
	public EmployeeResponse createEmployee(EmployeeRequest request) {

		Employee employee = Employee.builder().userId(UUID.randomUUID()) // Temporary. Later we'll use the Auth Service
																			// userId.
				.employeeCode(request.getEmployeeCode()).firstName(request.getFirstName())
				.lastName(request.getLastName()).department(request.getDepartment())
				.designation(request.getDesignation()).phone(request.getPhone()).status(EmployeeStatus.ACTIVE)
				.createdAt(LocalDateTime.now()).updatedAt(LocalDateTime.now()).build();

		employeeRepository.save(employee);

		return mapToResponse(employee);
	}

	@Override
	public EmployeeResponse createEmployee(UUID userId, EmployeeRequest request) {

		if (employeeRepository.existsByEmployeeCode(request.getEmployeeCode())) {
			throw new RuntimeException("Employee code already exists");
		}

		Employee employee = Employee.builder().userId(userId).employeeCode(request.getEmployeeCode())
				.firstName(request.getFirstName()).lastName(request.getLastName()).department(request.getDepartment())
				.designation(request.getDesignation()).phone(request.getPhone()).status(request.getStatus())
				.joiningDate(request.getJoiningDate()).createdAt(LocalDateTime.now()).updatedAt(LocalDateTime.now())
				.build();

		return mapToResponse(employeeRepository.save(employee));
	}

	@Override
	public EmployeeResponse getEmployee(UUID id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found"));

		return mapToResponse(employee);
	}

	@Override
	public List<EmployeeResponse> getAllEmployees() {

		return employeeRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
	}

	@Override
	public EmployeeResponse updateEmployee(UUID id, EmployeeRequest request) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found"));

		employee.setFirstName(request.getFirstName());
		employee.setLastName(request.getLastName());
		employee.setDepartment(request.getDepartment());
		employee.setDesignation(request.getDesignation());
		employee.setPhone(request.getPhone());
		employee.setStatus(request.getStatus());
		employee.setJoiningDate(request.getJoiningDate());
		employee.setUpdatedAt(LocalDateTime.now());

		return mapToResponse(employeeRepository.save(employee));
	}

	@Override
	public void deleteEmployee(UUID id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found"));

		employeeRepository.delete(employee);
	}

	private EmployeeResponse mapToResponse(Employee employee) {

		return EmployeeResponse.builder().id(employee.getId()).userId(employee.getUserId())
				.employeeCode(employee.getEmployeeCode()).firstName(employee.getFirstName())
				.lastName(employee.getLastName()).department(employee.getDepartment())
				.designation(employee.getDesignation()).phone(employee.getPhone()).status(employee.getStatus())
				.joiningDate(employee.getJoiningDate()).createdAt(employee.getCreatedAt())
				.updatedAt(employee.getUpdatedAt()).build();
	}

	@Override
	public EmployeeResponse activateEmployee(UUID id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public EmployeeResponse deactivateEmployee(UUID id) {
		// TODO Auto-generated method stub
		return null;
	}
}
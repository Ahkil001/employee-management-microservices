package com.employee.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.employee.dto.EmployeeRequest;
import com.employee.dto.EmployeeResponse;
import com.employee.dto.EmployeeUpdateRequest;
import com.employee.dto.InternalEmployeeResponse;
import com.employee.entity.Employee;
import com.employee.exception.BadRequestException;
import com.employee.exception.ResourceNotFoundException;
import com.employee.repo.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository repository;

	@Override
	public EmployeeResponse createEmployee(EmployeeRequest request) {

		if (repository.existsByEmployeeCode(request.getEmployeeCode())) {
			throw new BadRequestException("Employee code already exists.");
		}

		if (repository.existsByUserId(request.getUserId())) {
			throw new BadRequestException("Employee already exists for this user.");
		}

		Employee employee = Employee.builder().id(UUID.randomUUID()).userId(request.getUserId())
				.employeeCode(request.getEmployeeCode()).firstName(request.getFirstName())
				.lastName(request.getLastName()).department(request.getDepartment())
				.designation(request.getDesignation()).mobile(request.getMobile()).joiningDate(request.getJoiningDate())
				.status("A").createdAt(LocalDateTime.now()).updatedAt(LocalDateTime.now()).build();

		repository.save(employee);

		return map(employee);
	}

	@Override
	public EmployeeResponse updateEmployee(UUID id, EmployeeUpdateRequest request) {

		Employee employee = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		employee.setFirstName(request.getFirstName());
		employee.setLastName(request.getLastName());
		employee.setDepartment(request.getDepartment());
		employee.setDesignation(request.getDesignation());
		employee.setMobile(request.getMobile());
		employee.setJoiningDate(request.getJoiningDate());
		employee.setUpdatedAt(LocalDateTime.now());

		repository.save(employee);

		return map(employee);
	}

	@Override
	public EmployeeResponse activateEmployee(UUID id) {

		Employee employee = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		employee.setStatus("A");
		employee.setUpdatedAt(LocalDateTime.now());

		repository.save(employee);

		return map(employee);
	}

	@Override
	public EmployeeResponse deactivateEmployee(UUID id) {

		Employee employee = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		employee.setStatus("I");
		employee.setUpdatedAt(LocalDateTime.now());

		repository.save(employee);

		return map(employee);
	}

	@Override
	public EmployeeResponse getEmployeeById(UUID id) {

		Employee employee = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		return map(employee);
	}

	@Override
	public List<EmployeeResponse> getAllEmployees() {

		return repository.findAll().stream().map(this::map).collect(Collectors.toList());
	}

	@Override
	public EmployeeResponse getEmployeeByUserId(UUID userId) {

		Employee employee = repository.findByUserId(userId)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		return map(employee);
	}

	@Override
	public InternalEmployeeResponse getInternalEmployee(UUID id) {

		Employee employee = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		return InternalEmployeeResponse.builder().id(employee.getId()).userId(employee.getUserId())
				.status(employee.getStatus()).build();
	}

	private EmployeeResponse map(Employee employee) {

		return EmployeeResponse.builder().id(employee.getId()).userId(employee.getUserId())
				.employeeCode(employee.getEmployeeCode()).firstName(employee.getFirstName())
				.lastName(employee.getLastName()).department(employee.getDepartment())
				.designation(employee.getDesignation()).mobile(employee.getMobile())
				.joiningDate(employee.getJoiningDate()).status(employee.getStatus()).build();
	}
}
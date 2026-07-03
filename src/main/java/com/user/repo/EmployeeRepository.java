package com.user.repo;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.user.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

	Optional<Employee> findByUserId(UUID userId);

	Optional<Employee> findByEmployeeCode(String employeeCode);

	boolean existsByEmployeeCode(String employeeCode);

}
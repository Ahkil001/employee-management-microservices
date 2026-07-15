package com.employee.dto;

import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InternalEmployeeResponse {

	private UUID id;

	private UUID userId;

	private String status;
}
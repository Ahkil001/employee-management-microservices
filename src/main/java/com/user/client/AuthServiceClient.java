package com.user.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import com.user.dto.UserResponse;

@FeignClient(name = "authentication-service")
public interface AuthServiceClient {

	@GetMapping("/api/auth/validate")
	UserResponse validateToken(@RequestHeader("Authorization") String token);

}
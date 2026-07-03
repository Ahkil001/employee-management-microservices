package com.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.dto.UserProfileRequest;
import com.user.dto.UserProfileResponse;
import com.user.service.UserProfileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
public class UserProfileController {

	private final UserProfileService userProfileService;

	// Create Profile
	@PostMapping("/{userId}")
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	public ResponseEntity<UserProfileResponse> createProfile(@RequestHeader("Authorization") String token,
			@RequestBody UserProfileRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(userProfileService.createProfile(token, request));
	}

	// Get Profile
	@GetMapping("/{userId}")
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	public ResponseEntity<UserProfileResponse> getProfile(@RequestHeader("Authorization") String token,
			@RequestBody UserProfileRequest request) {

		return ResponseEntity.ok(userProfileService.getProfileByUserId(token));
	}

	// Update Profile
	@PutMapping("/{userId}")
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	public ResponseEntity<UserProfileResponse> updateProfile(@RequestHeader("Authorization") String token,
			@RequestBody UserProfileRequest request) {

		return ResponseEntity.ok(userProfileService.updateProfile(token, request));
	}

	// Delete Profile
	@DeleteMapping("/{userId}")
	public ResponseEntity<String> deleteProfile(@RequestHeader("Authorization") String token,
			@RequestBody UserProfileRequest request) {

		userProfileService.deleteProfile(token);

		return ResponseEntity.ok("Profile deleted successfully");
	}
}
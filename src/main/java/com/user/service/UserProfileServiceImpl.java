package com.user.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.user.client.AuthServiceClient;
import com.user.dto.UserProfileRequest;
import com.user.dto.UserProfileResponse;
import com.user.dto.UserResponse;
import com.user.entity.UserProfile;
import com.user.repo.UserProfileRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

	private final UserProfileRepository repository;
	private final AuthServiceClient authServiceClient;

	@Override
	public UserProfileResponse createProfile(String token, UserProfileRequest request) {

		UserResponse user = authServiceClient.validateToken(token);

		UUID userId = user.getId();

		if (repository.findByUserId(userId).isPresent()) {
			throw new RuntimeException("Profile already exists");
		}

		UserProfile profile = UserProfile.builder().userId(userId).firstName(request.getFirstName())
				.lastName(request.getLastName()).mobile(request.getMobile()).address(request.getAddress())
				.city(request.getCity()).state(request.getState()).country(request.getCountry())
				.pincode(request.getPincode()).build();

		profile = repository.save(profile);

		return map(profile);
	}

	@Override
	public UserProfileResponse getProfileByUserId(String token) {
		UserResponse user = authServiceClient.validateToken(token);

		UUID userId = user.getId();

		UserProfile profile = repository.findByUserId(userId)
				.orElseThrow(() -> new RuntimeException("Profile not found"));

		return map(profile);
	}

	@Override
	public UserProfileResponse updateProfile(String token, UserProfileRequest request) {
		UserResponse user = authServiceClient.validateToken(token);

		UserProfile profile = repository.findByUserId(user.getId())
				.orElseThrow(() -> new RuntimeException("Profile not found"));

		profile.setFirstName(request.getFirstName());
		profile.setLastName(request.getLastName());
		profile.setMobile(request.getMobile());
		profile.setAddress(request.getAddress());
		profile.setCity(request.getCity());
		profile.setState(request.getState());
		profile.setCountry(request.getCountry());
		profile.setPincode(request.getPincode());

		profile = repository.save(profile);

		return map(profile);
	}

	@Override
	public void deleteProfile(String token) {
		UserResponse user = authServiceClient.validateToken(token);
		UserProfile profile = repository.findByUserId(user.getId())
				.orElseThrow(() -> new RuntimeException("Profile not found"));

		repository.delete(profile);
	}

	private UserProfileResponse map(UserProfile profile) {

		return UserProfileResponse.builder().id(profile.getId()).userId(profile.getUserId())
				.firstName(profile.getFirstName()).lastName(profile.getLastName()).mobile(profile.getMobile())
				.address(profile.getAddress()).city(profile.getCity()).state(profile.getState())
				.country(profile.getCountry()).pincode(profile.getPincode()).createdAt(profile.getCreatedAt())
				.updatedAt(profile.getUpdatedAt()).build();
	}
}
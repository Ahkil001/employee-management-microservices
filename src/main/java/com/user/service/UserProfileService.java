package com.user.service;

import com.user.dto.UserProfileRequest;
import com.user.dto.UserProfileResponse;

public interface UserProfileService {

	UserProfileResponse createProfile(String token, UserProfileRequest request);

	UserProfileResponse getProfileByUserId(String token);

	UserProfileResponse updateProfile(String token, UserProfileRequest request);

	void deleteProfile(String token);
}
package com.user.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserProfileResponse {

    private UUID id;
    private UUID userId;

    private String firstName;
    private String lastName;
    private String mobile;
    private String address;
    private String city;
    private String state;
    private String country;
    private String pincode;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
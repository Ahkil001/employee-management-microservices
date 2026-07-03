package com.user.dto;

import lombok.Data;

@Data
public class UserProfileRequest {

    private String firstName;
    private String lastName;
    private String mobile;
    private String address;
    private String city;
    private String state;
    private String country;
    private String pincode;

}
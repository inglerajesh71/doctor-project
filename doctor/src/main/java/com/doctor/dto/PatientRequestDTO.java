package com.doctor.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PatientRequestDTO {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String address;
    private String dateOfBirth; // Handle date as a string in frontend, parse on backend
    private Long cityId;
    private String pinCode;

    // Getters and Setters
}


package com.doctor.dto;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class PatientResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String address;
    private String dateOfBirth;
    private String cityName;
    private String pinCode;

    // Getters and Setters
}


package com.doctor.dto;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
@Getter
@Setter
@ToString
public class DoctorDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address;
    private Long cityId;
    private String pinCode;
    @DateTimeFormat(pattern = "yyyy-MM-dd") // Ensure it's compatible with HTML date input
    private LocalDate dateOfBirth;
    private String qualification;
    private String speciality;
    @DateTimeFormat(pattern = "yyyy-MM-dd") // Ensure it's compatible with HTML date input
    private LocalDate dateOfPracticeStart;
    private String regNumber;
}

package com.doctor.dto;
import lombok.*;

@Getter
@Setter

public class PatientDTO{

    private Long id;
    private String phoneNumber;
    private String email;
    private String address;
}

package com.doctor.dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserResponseDTO {
    private String username;
    private String email;
    private String message;
}

package com.example.demo.dto.request;

import lombok.Data;

@Data
public class UserRegistrationRequestDto {
    private String username;
    private String password;
    private String fullName;
    private String email;
}

package com.example.demo.dto.response;

import lombok.Data;

import java.util.Set;

@Data
public class UserResponseDto {
    private Long id;
    private String username;
    private String fullName;
    private String email;
    private boolean enabled;
    private Set<String> roles;
}

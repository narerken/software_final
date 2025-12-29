package com.example.demo.service;

import com.example.demo.dto.request.UserCreateRequest;
import com.example.demo.dto.response.JwtResponse;
import com.example.demo.dto.response.UserResponse;

public interface AuthService {


    UserResponse register(UserCreateRequest request);

    JwtResponse login(String email, String password);

    void changePassword(Long userId, String oldPassword, String newPassword);
}

package com.example.demo.service;

import com.example.demo.dto.request.UserUpdateRequest;
import com.example.demo.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse getById(Long id);

    List<UserResponse> getAll();

    UserResponse updateProfile(Long userId, UserUpdateRequest request);

    void blockUser(Long userId);

    void deleteUser(Long userId);
}

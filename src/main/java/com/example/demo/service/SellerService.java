package com.example.demo.service;

import com.example.demo.dto.response.SellerResponse;

public interface SellerService {

    SellerResponse create(Long userId);

    SellerResponse getByUserId(Long userId);
}

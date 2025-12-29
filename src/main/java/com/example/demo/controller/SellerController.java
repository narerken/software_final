package com.example.demo.controller;

import com.example.demo.dto.response.SellerResponse;
import com.example.demo.service.SellerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sellers")
public class SellerController {

    private final SellerService sellerService;

    public SellerController(SellerService sellerService) {
        this.sellerService = sellerService;
    }

    @PostMapping("/{userId}")
    public SellerResponse create(@PathVariable Long userId) {
        return sellerService.create(userId);
    }

    @GetMapping("/by-user/{userId}")
    public SellerResponse getByUser(@PathVariable Long userId) {
        return sellerService.getByUserId(userId);
    }
}

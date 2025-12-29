package com.example.demo.service.impl;

import com.example.demo.dto.response.SellerResponse;
import com.example.demo.model.Seller;
import com.example.demo.model.User;
import com.example.demo.mapper.SellerMapper;
import com.example.demo.repository.SellerRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.SellerService;
import org.springframework.stereotype.Service;

@Service
public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;
    private final UserRepository userRepository;
    private final SellerMapper sellerMapper;

    public SellerServiceImpl(SellerRepository sellerRepository,
                             UserRepository userRepository,
                             SellerMapper sellerMapper) {
        this.sellerRepository = sellerRepository;
        this.userRepository = userRepository;
        this.sellerMapper = sellerMapper;
    }

    @Override
    public SellerResponse create(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Seller seller = new Seller();
        seller.setUser(user);
        seller.setActive(true);

        return sellerMapper.toResponse(sellerRepository.save(seller));
    }

    @Override
    public SellerResponse getByUserId(Long userId) {
        return sellerRepository.findByUserId(userId)
                .map(sellerMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Seller not found"));
    }
}

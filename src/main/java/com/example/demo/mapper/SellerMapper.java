package com.example.demo.mapper;

import com.example.demo.dto.response.SellerResponse;
import com.example.demo.model.Seller;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SellerMapper {

    @Mapping(target = "userId", source = "user.id")
    SellerResponse toResponse(Seller seller);
}

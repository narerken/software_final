package com.example.demo.mapper;

import com.example.demo.dto.response.CountryResponseDto;
import com.example.demo.model.Country;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CountryMapper {

    CountryResponseDto toResponse(Country country);
}

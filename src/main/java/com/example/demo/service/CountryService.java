package com.example.demo.service;

import com.example.demo.dto.request.CountryRequestDto;
import com.example.demo.dto.response.CountryResponseDto;

import java.util.List;

public interface CountryService {

    CountryResponseDto create(CountryRequestDto request);

    List<CountryResponseDto> getAll();
}

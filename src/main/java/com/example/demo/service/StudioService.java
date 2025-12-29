package com.example.demo.service;

import com.example.demo.dto.request.StudioRequestDto;
import com.example.demo.dto.response.StudioResponseDto;

import java.util.List;

public interface StudioService {

    StudioResponseDto create(StudioRequestDto request);

    List<StudioResponseDto> getAll();
}

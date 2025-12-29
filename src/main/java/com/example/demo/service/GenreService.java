package com.example.demo.service;

import com.example.demo.dto.request.GenreRequestDto;
import com.example.demo.dto.response.GenreResponseDto;

import java.util.List;

public interface GenreService {

    GenreResponseDto create(GenreRequestDto request);

    List<GenreResponseDto> getAll();

    void delete(Long id);
}

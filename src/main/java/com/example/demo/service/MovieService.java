package com.example.demo.service;

import com.example.demo.dto.request.MovieRequestDto;
import com.example.demo.dto.response.MovieResponseDto;

import java.util.List;

public interface MovieService {

    MovieResponseDto create(MovieRequestDto request);

    MovieResponseDto getById(Long id);

    List<MovieResponseDto> getAll();

    MovieResponseDto update(Long id, MovieRequestDto request);

    void delete(Long id);
}


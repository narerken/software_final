package com.example.demo.service.impl;

import com.example.demo.dto.request.GenreRequestDto;
import com.example.demo.dto.response.GenreResponseDto;
import com.example.demo.mapper.GenreMapper;
import com.example.demo.model.Genre;
import com.example.demo.repository.GenreRepository;
import com.example.demo.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    @Override
    public GenreResponseDto create(GenreRequestDto request) {
        Genre genre = new Genre();
        genre.setName(request.getName());
        return genreMapper.toResponse(genreRepository.save(genre));
    }

    @Override
    public List<GenreResponseDto> getAll() {
        return genreRepository.findAll()
                .stream()
                .map(genreMapper::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        genreRepository.deleteById(id);
    }
}

package com.example.demo.service.impl;

import com.example.demo.dto.request.MovieRequestDto;
import com.example.demo.dto.response.MovieResponseDto;
import com.example.demo.mapper.MovieMapper;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import com.example.demo.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final CountryRepository countryRepository;
    private final GenreRepository genreRepository;
    private final StudioRepository studioRepository;
    private final ActorRepository actorRepository;
    private final MovieMapper movieMapper;

    @Override
    public MovieResponseDto create(MovieRequestDto request) {
        Movie movie = movieMapper.toEntity(request);

        movie.setCountry(countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new RuntimeException("Country not found")));

        movie.setGenres(genreRepository.findAllById(request.getGenreIds()));

        movie.setStudio(studioRepository.findById(request.getStudioId())
                .orElseThrow(() -> new RuntimeException("Studio not found")));

        movie.setActors(actorRepository.findAllById(request.getActorIds()));

        return movieMapper.toResponse(movieRepository.save(movie));
    }

    @Override
    public MovieResponseDto getById(Long id) {
        return movieMapper.toResponse(
                movieRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Movie not found"))
        );
    }

    @Override
    public List<MovieResponseDto> getAll() {
        return movieRepository.findAll()
                .stream()
                .map(movieMapper::toResponse)
                .toList();
    }

    @Override
    public MovieResponseDto update(Long id, MovieRequestDto request) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        movie.setTitle(request.getTitle());
        movie.setYear(request.getYear());

        movie.setCountry(countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new RuntimeException("Country not found")));

        movie.setGenres(genreRepository.findAllById(request.getGenreIds()));

        movie.setStudio(studioRepository.findById(request.getStudioId())
                .orElseThrow(() -> new RuntimeException("Studio not found")));

        movie.setActors(actorRepository.findAllById(request.getActorIds()));

        return movieMapper.toResponse(movieRepository.save(movie));
    }

    @Override
    public void delete(Long id) {
        movieRepository.deleteById(id);
    }
}

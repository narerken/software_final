package com.example.demo.controller;

import com.example.demo.dto.request.MovieRequestDto;
import com.example.demo.dto.response.MovieResponseDto;
import com.example.demo.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @PostMapping
    public MovieResponseDto create(@RequestBody MovieRequestDto request) {
        return movieService.create(request);
    }

    @GetMapping
    public List<MovieResponseDto> getAll() {
        return movieService.getAll();
    }

    @GetMapping("/{id}")
    public MovieResponseDto getById(@PathVariable Long id) {
        return movieService.getById(id);
    }

    @PutMapping("/{id}")
    public MovieResponseDto update(
            @PathVariable Long id,
            @RequestBody MovieRequestDto request
    ) {
        return movieService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        movieService.delete(id);
    }
}

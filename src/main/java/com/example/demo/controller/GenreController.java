package com.example.demo.controller;

import com.example.demo.dto.request.GenreRequestDto;
import com.example.demo.dto.response.GenreResponseDto;
import com.example.demo.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
@RequiredArgsConstructor
public class GenreController {

    private final GenreService genreService;

    @PostMapping
    public GenreResponseDto create(@RequestBody GenreRequestDto request) {
        return genreService.create(request);
    }

    @GetMapping
    public List<GenreResponseDto> getAll() {
        return genreService.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        genreService.delete(id);
    }
}

package com.example.demo.controller;

import com.example.demo.dto.request.CountryRequestDto;
import com.example.demo.dto.response.CountryResponseDto;
import com.example.demo.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
@RequiredArgsConstructor
public class CountryController {

    private final CountryService countryService;

    @PostMapping
    public CountryResponseDto create(@RequestBody CountryRequestDto request) {
        return countryService.create(request);
    }

    @GetMapping
    public List<CountryResponseDto> getAll() {
        return countryService.getAll();
    }
}

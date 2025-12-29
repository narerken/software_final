package com.example.demo.service.impl;

import com.example.demo.dto.request.CountryRequestDto;
import com.example.demo.dto.response.CountryResponseDto;
import com.example.demo.mapper.CountryMapper;
import com.example.demo.model.Country;
import com.example.demo.repository.CountryRepository;
import com.example.demo.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    @Override
    public CountryResponseDto create(CountryRequestDto request) {
        Country country = new Country();
        country.setName(request.getName());
        return countryMapper.toResponse(countryRepository.save(country));
    }

    @Override
    public List<CountryResponseDto> getAll() {
        return countryRepository.findAll()
                .stream()
                .map(countryMapper::toResponse)
                .toList();
    }
}


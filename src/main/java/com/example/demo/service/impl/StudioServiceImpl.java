package com.example.demo.service.impl;

import com.example.demo.dto.request.StudioRequestDto;
import com.example.demo.dto.response.StudioResponseDto;
import com.example.demo.mapper.StudioMapper;
import com.example.demo.model.Studio;
import com.example.demo.repository.StudioRepository;
import com.example.demo.service.StudioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudioServiceImpl implements StudioService {

    private final StudioRepository studioRepository;
    private final StudioMapper studioMapper;

    @Override
    public StudioResponseDto create(StudioRequestDto request) {
        Studio studio = new Studio();
        studio.setName(request.getName());
        return studioMapper.toResponse(studioRepository.save(studio));
    }

    @Override
    public List<StudioResponseDto> getAll() {
        return studioRepository.findAll()
                .stream()
                .map(studioMapper::toResponse)
                .toList();
    }
}


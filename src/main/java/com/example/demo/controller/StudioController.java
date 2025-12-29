package com.example.demo.controller;

import com.example.demo.dto.request.StudioRequestDto;
import com.example.demo.dto.response.StudioResponseDto;
import com.example.demo.service.StudioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/studios")
@RequiredArgsConstructor
public class StudioController {

    private final StudioService studioService;

    @PostMapping
    public StudioResponseDto create(@RequestBody StudioRequestDto request) {
        return studioService.create(request);
    }

    @GetMapping
    public List<StudioResponseDto> getAll() {
        return studioService.getAll();
    }
}

package com.example.demo.controller;

import com.example.demo.dto.request.ActorRequestDto;
import com.example.demo.dto.response.ActorResponseDto;
import com.example.demo.service.ActorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/actors")
@RequiredArgsConstructor
public class ActorController {

    private final ActorService actorService;

    @PostMapping
    public ActorResponseDto create(@RequestBody ActorRequestDto request) {
        return actorService.create(request);
    }

    @GetMapping
    public List<ActorResponseDto> getAll() {
        return actorService.getAll();
    }
}

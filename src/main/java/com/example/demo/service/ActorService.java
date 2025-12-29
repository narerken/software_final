package com.example.demo.service;

import com.example.demo.dto.request.ActorRequestDto;
import com.example.demo.dto.response.ActorResponseDto;

import java.util.List;

public interface ActorService {

    ActorResponseDto create(ActorRequestDto request);

    List<ActorResponseDto> getAll();
}

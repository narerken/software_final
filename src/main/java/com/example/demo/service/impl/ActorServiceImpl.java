package com.example.demo.service.impl;

import com.example.demo.dto.request.ActorRequestDto;
import com.example.demo.dto.response.ActorResponseDto;
import com.example.demo.mapper.ActorMapper;
import com.example.demo.model.Actor;
import com.example.demo.repository.ActorRepository;
import com.example.demo.service.ActorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActorServiceImpl implements ActorService {

    private final ActorRepository actorRepository;
    private final ActorMapper actorMapper;

    @Override
    public ActorResponseDto create(ActorRequestDto request) {
        Actor actor = new Actor();
        actor.setFullName(request.getFullName());
        actor.setBirthDate(request.getBirthDate());
        return actorMapper.toResponse(actorRepository.save(actor));
    }

    @Override
    public List<ActorResponseDto> getAll() {
        return actorRepository.findAll()
                .stream()
                .map(actorMapper::toResponse)
                .toList();
    }
}


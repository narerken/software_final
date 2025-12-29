package com.example.demo.mapper;

import com.example.demo.dto.response.ActorResponseDto;
import com.example.demo.model.Actor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ActorMapper {

    ActorResponseDto toResponse(Actor actor);
}

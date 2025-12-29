package com.example.demo.mapper;

import com.example.demo.dto.response.StudioResponseDto;
import com.example.demo.model.Studio;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudioMapper {

    StudioResponseDto toResponse(Studio studio);
}
package com.example.demo.mapper;

import com.example.demo.dto.response.GenreResponseDto;
import com.example.demo.model.Genre;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GenreMapper {

    GenreResponseDto toResponse(Genre genre);
}
package com.example.demo.mapper;

import com.example.demo.dto.request.MovieRequestDto;
import com.example.demo.dto.response.MovieResponseDto;
import com.example.demo.model.Movie;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        uses = {
                GenreMapper.class,
                CountryMapper.class,
                StudioMapper.class,
                ActorMapper.class
        }
)
public interface MovieMapper {

    // REQUEST -> ENTITY
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "country", ignore = true)
    @Mapping(target = "genres", ignore = true)
    @Mapping(target = "studio", ignore = true)
    @Mapping(target = "actors", ignore = true)
    Movie toEntity(MovieRequestDto dto);

    // ENTITY -> RESPONSE
    MovieResponseDto toResponse(Movie movie);
}
package com.example.demo.mapper;

import com.example.demo.dto.request.MovieRequestDto;
import com.example.demo.dto.response.MovieResponseDto;
import com.example.demo.model.Movie;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MovieMapperTest {

    @Autowired
    private MovieMapper movieMapper;

    @Test
    void toEntityTest() {
        MovieRequestDto dto = new MovieRequestDto();
        dto.setTitle("Inception");
        dto.setYear(2010);

        Movie entity = movieMapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertEquals(dto.getTitle(), entity.getTitle());
        Assertions.assertEquals(dto.getYear(), entity.getYear());
        Assertions.assertNull(entity.getCountry());
        Assertions.assertNull(entity.getGenres());
        Assertions.assertNull(entity.getStudio());
        Assertions.assertNull(entity.getActors());
    }

    @Test
    void toResponseTest() {
        Movie movie = new Movie();
        movie.setId(1L);
        movie.setTitle("Inception");
        movie.setYear(2010);

        MovieResponseDto dto = movieMapper.toResponse(movie);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(movie.getId(), dto.getId());
        Assertions.assertEquals(movie.getTitle(), dto.getTitle());
        Assertions.assertEquals(movie.getYear(), dto.getYear());
    }
}

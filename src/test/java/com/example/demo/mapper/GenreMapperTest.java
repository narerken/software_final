package com.example.demo.mapper;

import com.example.demo.dto.response.GenreResponseDto;
import com.example.demo.model.Genre;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class GenreMapperTest {

    @Autowired
    private GenreMapper genreMapper;

    @Test
    void toResponseTest() {
        Genre genre = new Genre();
        genre.setId(1L);
        genre.setName("Action");

        GenreResponseDto dto = genreMapper.toResponse(genre);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(genre.getId(), dto.getId());
        Assertions.assertEquals(genre.getName(), dto.getName());
    }
}

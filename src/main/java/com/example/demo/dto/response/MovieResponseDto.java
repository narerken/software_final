package com.example.demo.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieResponseDto {

    private Long id;
    private String title;
    private int year;

    private CountryResponseDto country;
    private List<GenreResponseDto> genres;
    private StudioResponseDto studio;
    private List<ActorResponseDto> actors;
}

package com.example.demo.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieRequestDto {

    private String title;
    private int year;

    private Long countryId;
    private List<Long> genreIds;
    private Long studioId;
    private List<Long> actorIds;
}


package com.example.demo.service;

import com.example.demo.dto.request.MovieRequestDto;
import com.example.demo.dto.response.MovieResponseDto;
import com.example.demo.mapper.MovieMapper;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import com.example.demo.service.impl.MovieServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MovieServiceTest {

    @Mock
    private MovieRepository movieRepository;
    @Mock
    private CountryRepository countryRepository;
    @Mock
    private GenreRepository genreRepository;
    @Mock
    private StudioRepository studioRepository;
    @Mock
    private ActorRepository actorRepository;
    @Mock
    private MovieMapper movieMapper;

    @InjectMocks
    private MovieServiceImpl movieService;

    private Movie movie;
    private MovieRequestDto movieRequestDto;
    private MovieResponseDto movieResponseDto;
    private Country country;
    private Studio studio;
    private List<Genre> genres;
    private List<Actor> actors;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        country = new Country();
        country.setId(1L);
        country.setName("USA");

        studio = new Studio();
        studio.setId(1L);
        studio.setName("Warner Bros");

        genres = List.of(
                new Genre(1L, "Action"),
                new Genre(2L, "Drama")
        );

        actors = List.of(
                new Actor(1L, "Keanu Reeves", LocalDate.of(1964, 9, 2)),
                new Actor(2L, "Laurence Fishburne", LocalDate.of(1961, 7, 30))
        );

        movie = new Movie();
        movie.setId(1L);
        movie.setTitle("Matrix");
        movie.setYear(1999);
        movie.setCountry(country);
        movie.setStudio(studio);
        movie.setGenres(genres);
        movie.setActors(actors);

        movieRequestDto = new MovieRequestDto();
        movieRequestDto.setTitle("Matrix");
        movieRequestDto.setYear(1999);
        movieRequestDto.setCountryId(1L);
        movieRequestDto.setStudioId(1L);
        movieRequestDto.setGenreIds(List.of(1L, 2L));
        movieRequestDto.setActorIds(List.of(1L, 2L));

        movieResponseDto = new MovieResponseDto();
        movieResponseDto.setTitle("Matrix");
        movieResponseDto.setYear(1999);
    }

    @Test
    void create_ShouldReturnMovieResponse() {
        when(movieMapper.toEntity(movieRequestDto)).thenReturn(movie);
        when(countryRepository.findById(1L)).thenReturn(Optional.of(country));
        when(studioRepository.findById(1L)).thenReturn(Optional.of(studio));
        when(genreRepository.findAllById(List.of(1L, 2L))).thenReturn(genres);
        when(actorRepository.findAllById(List.of(1L, 2L))).thenReturn(actors);
        when(movieRepository.save(movie)).thenReturn(movie);
        when(movieMapper.toResponse(movie)).thenReturn(movieResponseDto);

        MovieResponseDto response = movieService.create(movieRequestDto);

        assertNotNull(response);
        assertEquals("Matrix", response.getTitle());
        verify(movieRepository).save(movie);
    }

    @Test
    void getById_ShouldReturnMovieResponse() {
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(movieMapper.toResponse(movie)).thenReturn(movieResponseDto);

        MovieResponseDto response = movieService.getById(1L);

        assertNotNull(response);
        assertEquals("Matrix", response.getTitle());
    }

    @Test
    void getAll_ShouldReturnListOfMovies() {
        Movie movie2 = new Movie();
        movie2.setTitle("John Wick");
        movie2.setYear(2014);

        when(movieRepository.findAll()).thenReturn(List.of(movie, movie2));
        when(movieMapper.toResponse(movie)).thenReturn(movieResponseDto);
        when(movieMapper.toResponse(movie2)).thenReturn(new MovieResponseDto() {{
            setTitle("John Wick");
            setYear(2014);
        }});

        List<MovieResponseDto> list = movieService.getAll();

        assertEquals(2, list.size());
        assertEquals("Matrix", list.get(0).getTitle());
        assertEquals("John Wick", list.get(1).getTitle());
    }

    @Test
    void update_ShouldReturnUpdatedMovieResponse() {
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(countryRepository.findById(1L)).thenReturn(Optional.of(country));
        when(studioRepository.findById(1L)).thenReturn(Optional.of(studio));
        when(genreRepository.findAllById(List.of(1L, 2L))).thenReturn(genres);
        when(actorRepository.findAllById(List.of(1L, 2L))).thenReturn(actors);
        when(movieRepository.save(movie)).thenReturn(movie);
        when(movieMapper.toResponse(movie)).thenReturn(movieResponseDto);

        MovieResponseDto response = movieService.update(1L, movieRequestDto);

        assertNotNull(response);
        assertEquals("Matrix", response.getTitle());
    }

    @Test
    void delete_ShouldCallRepositoryDelete() {
        movieService.delete(1L);
        verify(movieRepository).deleteById(1L);
    }
}

package com.moviesmagic.movieservice.controller;

import com.moviesmagic.movieservice.domain.MovieDTO;
import com.moviesmagic.movieservice.domain.api.response.PagedResponse;
import com.moviesmagic.movieservice.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/movies")
@Tag(name = "Movie Api", description = "API for fetching movie data")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class MovieController {

    private final MovieService movieService;
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/now-playing")
    @Operation(summary = "Get the list of movies currently playing")
    public Mono<PagedResponse<MovieDTO>> getNowPlaying(@RequestParam(defaultValue = "1") int page) {
        return movieService.getNowPlaying(page);
    }

    @GetMapping("/upcoming")
    @Operation(summary = "Get the list of upcoming movies")
    public Mono<PagedResponse<MovieDTO>> getUpcoming(@RequestParam(defaultValue = "1") int page) {
        return movieService.getUpcoming(page);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get movie by id")
    public Mono<MovieDTO> getMovieById(@PathVariable String id) {
        return movieService.getMovieById(id);
    }
}

package com.moviesmagic.movieservice.controller;

import com.moviesmagic.movieservice.domain.MovieDTO;
import com.moviesmagic.movieservice.domain.api.response.PagedResponse;
import com.moviesmagic.movieservice.service.MovieService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/now-playing")
    public Mono<PagedResponse<MovieDTO>> getNowPlaying(@RequestParam(defaultValue = "1") int page) {
        return movieService.getNowPlaying(page);
    }

    @GetMapping("/upcoming")
    public Mono<PagedResponse<MovieDTO>> getUpcoming(@RequestParam(defaultValue = "1") int page) {
        return movieService.getUpcoming(page);
    }

    @GetMapping("/{id}")
    public Mono<MovieDTO> getMovieById(@PathVariable String id) {
        return movieService.getMovieById(id);
    }
}

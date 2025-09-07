package com.moviesmagic.movieservice.service;

import com.moviesmagic.movieservice.domain.MovieDTO;
import com.moviesmagic.movieservice.domain.api.response.PagedResponse;
import reactor.core.publisher.Mono;

public interface MovieService {

    Mono<PagedResponse<MovieDTO>> getNowPlaying(int page);
    Mono<PagedResponse<MovieDTO>> getUpcoming(int page);
    Mono<MovieDTO> getMovieById(String id);
}

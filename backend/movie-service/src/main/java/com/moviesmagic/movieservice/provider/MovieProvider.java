package com.moviesmagic.movieservice.provider;

import com.moviesmagic.movieservice.domain.MovieDTO;
import com.moviesmagic.movieservice.domain.api.response.PagedResponse;
import reactor.core.publisher.Mono;

public interface MovieProvider {
    Mono<PagedResponse<MovieDTO>> getNowPlaying(int page);
    Mono<PagedResponse<MovieDTO>> getUpcoming(int page);
    Mono<MovieDTO> getMovieById(String id);
}

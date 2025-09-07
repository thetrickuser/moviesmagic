package com.moviesmagic.movieservice.service.impl;

import com.moviesmagic.movieservice.domain.MovieDTO;
import com.moviesmagic.movieservice.domain.api.response.PagedResponse;
import com.moviesmagic.movieservice.provider.MovieProvider;
import com.moviesmagic.movieservice.service.MovieService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieProvider movieProvider;

    public MovieServiceImpl(MovieProvider movieProvider) {
        this.movieProvider = movieProvider;
    }

    @Override
    public Mono<PagedResponse<MovieDTO>> getNowPlaying(int page) {
        return movieProvider.getNowPlaying(page);
    }

    @Override
    public Mono<PagedResponse<MovieDTO>> getUpcoming(int page) {
        return movieProvider.getUpcoming(page);
    }

    @Override
    public Mono<MovieDTO> getMovieById(String id) {
        return movieProvider.getMovieById(id);
    }
}

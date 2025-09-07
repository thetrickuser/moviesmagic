package com.moviesmagic.movieservice.provider.tmdb;

import com.moviesmagic.movieservice.domain.MovieDTO;
import com.moviesmagic.movieservice.domain.api.response.PagedResponse;
import com.moviesmagic.movieservice.provider.MovieProvider;
import com.moviesmagic.movieservice.provider.tmdb.dto.TmdbMovieDetails;
import com.moviesmagic.movieservice.provider.tmdb.dto.TmdbNowPlayingResponse;
import com.moviesmagic.movieservice.provider.tmdb.mapper.TmdbMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class TmdbMovieProvider implements MovieProvider {

    private final WebClient webClient;
    private final TmdbMapper mapper;
    private final String accessToken;

    public TmdbMovieProvider(WebClient.Builder webClientBuilder, TmdbMapper mapper,
                             @Value("${app.tmdb.base-url}") String baseUrl,
                             @Value("${app.tmdb.access-token}") String token) {
        this.webClient = webClientBuilder.baseUrl(baseUrl).build();
        this.mapper = mapper;
        this.accessToken = token;
    }

    @Override
    public Mono<PagedResponse<MovieDTO>> getNowPlaying(int page) {
        return webClient.get()
                .uri("/movie/now_playing?page={page}", page)
                .header("Authorization", "Bearer " + accessToken)
                .retrieve()
                .bodyToMono(TmdbNowPlayingResponse.class)
                .map(response -> new PagedResponse<>(
                        response.page(),
                        response.total_pages(),
                        response.results().stream()
                                .map(mapper::toMovieDto)
                                .toList()
                ));
    }

    @Override
    public Mono<PagedResponse<MovieDTO>> getUpcoming(int page) {
        return webClient.get()
                .uri("/movie/upcoming?page={page}", page)
                .header("Authorization", "Bearer " + accessToken)
                .retrieve()
                .bodyToMono(TmdbNowPlayingResponse.class)
                .map(response ->
                        new PagedResponse<>(
                                response.page(),
                                response.total_pages(),
                                response.results().stream()
                                        .map(mapper::toMovieDto)
                                        .toList()
                        ));
    }

    @Override
    public Mono<MovieDTO> getMovieById(String id) {
        return webClient.get()
                .uri("/movie/{id}", id)
                .header("Authorization", "Bearer " + accessToken)
                .retrieve()
                .bodyToMono(TmdbMovieDetails.class)
                .map(mapper::toMovieDto);
    }
}

package com.moviesmagic.movieservice.provider.tmdb.dto;

import java.time.LocalDate;
import java.util.List;

public record TmdbNowPlayingResponse(
    Dates dates,
    int page,
    List<TmdbMovieSummary> results,
    int total_pages,
    int total_results
) {}


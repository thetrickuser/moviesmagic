package com.moviesmagic.movieservice.provider.tmdb.dto;

import java.util.List;

public record TmdbMovieSummary(
    int id,
    String title,
    String original_title,
    String overview,
    String release_date,
    List<Integer> genre_ids,
    String poster_path,
    String backdrop_path,
    double popularity,
    double vote_average,
    int vote_count,
    boolean adult
) {}

package com.moviesmagic.movieservice.provider.tmdb.dto;

import java.util.List;

public record TmdbMovieDetails(
    int id,
    String title,
    String original_title,
    String overview,
    String release_date,
    List<TmdbGenre> genres,
    int runtime,
    String poster_path,
    String backdrop_path,
    String imdb_id,
    List<TmdbCompany> production_companies,
    List<TmdbCountry> production_countries,
    List<TmdbLanguage> spoken_languages,
    double popularity,
    double vote_average,
    int vote_count,
    String status,
    String tagline
) {}

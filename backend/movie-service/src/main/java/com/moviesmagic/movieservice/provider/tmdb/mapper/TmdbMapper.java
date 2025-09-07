package com.moviesmagic.movieservice.provider.tmdb.mapper;

import com.moviesmagic.movieservice.domain.MovieDTO;
import com.moviesmagic.movieservice.provider.tmdb.dto.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.UUID;

@Component
public class TmdbMapper {

    public MovieDTO toMovieDto(TmdbMovieSummary tm) {
        return new MovieDTO(
            UUID.randomUUID(),
            String.valueOf(tm.id()),
            null,
            tm.title(),
            tm.original_title(),
            tm.overview(),
            parseDate(tm.release_date()),
            null, // genre names not available in summary
            null,
            buildImageUrl(tm.poster_path()),
            buildImageUrl(tm.backdrop_path()),
            tm.popularity(),
            tm.vote_average(),
            tm.vote_count(),
            null, null, null, null
        );
    }

    public MovieDTO toMovieDto(TmdbMovieDetails td) {
        return new MovieDTO(
            UUID.randomUUID(),
            String.valueOf(td.id()),
            td.imdb_id(),
            td.title(),
            td.original_title(),
            td.overview(),
            parseDate(td.release_date()),
            td.genres().stream().map(TmdbGenre::name).toList(),
            td.runtime(),
            buildImageUrl(td.poster_path()),
            buildImageUrl(td.backdrop_path()),
            td.popularity(),
            td.vote_average(),
            td.vote_count(),
            td.tagline(),
            td.production_companies().stream().map(TmdbCompany::name).toList(),
            td.production_countries().stream().map(TmdbCountry::name).toList(),
            td.spoken_languages().stream().map(TmdbLanguage::english_name).toList()
        );
    }

    private LocalDate parseDate(String d) {
        return (d == null || d.isEmpty()) ? null : LocalDate.parse(d);
    }

    private String buildImageUrl(String path) {
        return path == null ? null : "https://image.tmdb.org/t/p/w500" + path;
    }
}

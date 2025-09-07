package com.moviesmagic.movieservice.domain;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record MovieDTO(
    UUID id,
    String externalId,
    String imdbId,
    String title,
    String originalTitle,
    String overview,
    LocalDate releaseDate,
    List<String> genres,
    Integer runtimeMinutes,
    String posterUrl,
    String backdropUrl,
    Double popularity,
    Double averageVote,
    Integer voteCount,
    String tagline,
    List<String> productionCompanies,
    List<String> productionCountries,
    List<String> spokenLanguages
) {}

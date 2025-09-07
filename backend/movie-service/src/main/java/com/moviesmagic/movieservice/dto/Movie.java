package com.moviesmagic.movieservice.dto;

import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

public record Movie(
        UUID id,
        Map<String, String> externalIds,
        String title,
        String originalTitle,
        String overview,
        LocalDate releaseDate
) {}

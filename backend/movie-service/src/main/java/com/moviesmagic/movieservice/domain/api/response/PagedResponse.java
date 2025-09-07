package com.moviesmagic.movieservice.domain.api.response;

import java.util.List;

public record PagedResponse<T>(
    int page,
    int totalPages,
    List<T> results
) {}

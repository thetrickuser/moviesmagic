import { createApi, fetchBaseQuery } from "@reduxjs/toolkit/query/react";

export interface Movie {
    id: number;
    externalId: string;
    imdbId: string;
    title: string;
    overview: string;
    releaseDate: string;
    posterUrl: string;
    backdropUrl?: string;
    voteAverage?: number;
    voteCount?: number;
    popularity?: number;
    genres: [string];
    runtimeMinutes: number;
    tagline?: string;
}

export interface PagedResponse<T> {
    page: number;
    totalPages: number;
    totalResults: number;
    results: T[];
}

export const movieApi = createApi({
        reducerPath: "movieApi",
        baseQuery: fetchBaseQuery({
            baseUrl: "http://localhost:8080/api/movies", // <-- your backend base URL
        }),
        endpoints: (builder) => ({
            getNowPlayingMovies: builder.query<PagedResponse<Movie>, number | void>({
            query: (page = 1) => `/now-playing?page=${page}`,
        }),
            getMovieById: builder.query<Movie, number>({
            query: (id) => `/${id}`,
        }),
    }),
    });

export const {
    useGetNowPlayingMoviesQuery,
    useGetMovieByIdQuery
} = movieApi;

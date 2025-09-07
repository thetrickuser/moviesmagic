import { createApi, fetchBaseQuery } from "@reduxjs/toolkit/query/react";

export const movieApi = createApi({
  reducerPath: "movieApi",
  baseQuery: fetchBaseQuery({
    baseUrl: "https://api.themoviedb.org/3/",
    headers: {
      accept: "application/json",
      Authorization: `Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI5MWEyN2Q1MzViOTc0MzA1YTJjZjBmZmI5YzQ1NTZhMyIsIm5iZiI6MTcyNTE3NjY2MS44NzksInN1YiI6IjY2ZDQxYjU1ODY4MDQ0Njk0MjRjYzVmOSIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.5TRui8EvvI5Y0h_q-sAWJGCu5KYlmONYwVHRSI26H8Q`,
    }
  }),
  endpoints: (builder) => ({
    getAllMovies: builder.query({
      query: () => "movie/now_playing?language=en-US&page=1",
      transformResponse: (response) => response.results,
    }),
    getMovieById: builder.query({
      query: (id) => `movie/${id}`,
    })
  })
})

export const { useGetAllMoviesQuery, useGetMovieByIdQuery } = movieApi

package com.MovieReviewSystem.ReviewService.dto;

public record MovieResponse(
        Long movieId,
        String movieName,
        String genre,
        Integer releaseYear
) {
}

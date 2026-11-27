package com.MovieReviewSystem.ReviewService.dto;

import java.time.LocalDateTime;

public record ReviewResponse(
        Long reviewId,
        Long movieId,
        String reviewerName,
        Long rating,
        String comments,
        LocalDateTime createdDate
) {
}

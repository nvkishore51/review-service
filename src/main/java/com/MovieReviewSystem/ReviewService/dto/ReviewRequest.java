package com.MovieReviewSystem.ReviewService.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ReviewRequest(
    @NotNull
    Long movieId,

    @NotBlank
    String reviewerName,

    @Min(1)
    @Max(5)
    Long rating,

    @NotBlank
    String comments
){}

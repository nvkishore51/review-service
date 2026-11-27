package com.MovieReviewSystem.ReviewService.dto;

import java.time.LocalDateTime;

public record ServiceStatus(
        LocalDateTime timeStamp,
        int status,
        String message
) {
}

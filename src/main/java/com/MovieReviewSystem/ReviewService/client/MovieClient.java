package com.MovieReviewSystem.ReviewService.client;

import com.MovieReviewSystem.ReviewService.dto.MovieResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name="${movieService.name}",
            url="${movieService.url}"
)
public interface MovieClient {
    @GetMapping("/{movieId}")
    MovieResponse getMovie(@PathVariable Long movieId);
}

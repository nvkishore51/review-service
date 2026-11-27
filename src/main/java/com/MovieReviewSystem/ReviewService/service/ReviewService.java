package com.MovieReviewSystem.ReviewService.service;

import com.MovieReviewSystem.ReviewService.client.MovieClient;
import com.MovieReviewSystem.ReviewService.customExceptions.MovieNotFoundException;
import com.MovieReviewSystem.ReviewService.customExceptions.ReviewNotFoundException;
import com.MovieReviewSystem.ReviewService.dto.ReviewRequest;
import com.MovieReviewSystem.ReviewService.dto.ReviewResponse;
import com.MovieReviewSystem.ReviewService.entity.Review;
import com.MovieReviewSystem.ReviewService.repository.ReviewRepository;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
//@RequiredArgsConstructor
@Profile("prod")
public class ReviewService {
    private static final Logger logger= LogManager.getLogger(ReviewService.class);

    private final ReviewRepository reviewRepository;
    private final MovieClient movieClient;

    public ReviewService(ReviewRepository reviewRepository, MovieClient movieClient) {
        this.reviewRepository = reviewRepository;
        this.movieClient = movieClient;
    }


    @Retry(
            name="${movieService.name}",
            fallbackMethod = "movieFallback"
    )
    @CircuitBreaker(
            name="${movieService.name}",
            fallbackMethod = "movieFallback"
    )
    @RateLimiter(
            name="${movieService.name}"
    )
    public ReviewResponse createReview(ReviewRequest reviewRequest){
        logger.info("createReview :: Creating or Adding a review started.");

        try{
            movieClient.getMovie(reviewRequest.movieId());
        } catch (FeignException.NotFound fex){
            throw new MovieNotFoundException("Movie not found with id: "+reviewRequest.movieId());
        }

        Review review=new Review();
        review.setMovieId(reviewRequest.movieId());
        review.setReviewerName(reviewRequest.reviewerName());
        review.setRating(reviewRequest.rating());
        review.setComments(reviewRequest.comments());
        review.setCreatedDate(LocalDateTime.now());

        logger.info("createReview :: movie id : {}",review.getMovieId());
        logger.info("createReview :: reviewer name : {}",review.getReviewerName());
        logger.info("createReview :: rating : {}",review.getRating());
        logger.info("createReview :: comments : {}",review.getComments());

        Review savedReview=reviewRepository.save(review);
        logger.info("createReview :: Creating or Adding a review completed.");
        return mapToResponse(savedReview);
    }

    @Transactional(readOnly=true)
    public List<ReviewResponse> getAllReviews(){
        logger.info("getAllReviews :: Fetching all the reviews");
        return reviewRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    public ReviewResponse getReview(Long reviewId){
        logger.info("getReview :: Fetching the review for the given review id : {}", reviewId);
        Review review=reviewRepository.findById(reviewId)
                .orElseThrow(()->new ReviewNotFoundException("Review not found with id "+reviewId));
        return mapToResponse(review);
    }

    public List<ReviewResponse> getReviewsByMovie(Long movieId){
        logger.info("getReviewsByMovie :: Fetching the review for the given movie id : {}", movieId);
        return reviewRepository.findByMovieId(movieId).stream().map(this::mapToResponse).toList();
    }

    public void deleteReview(Long reviewId){
        logger.info("deleteRow :: Deleting the review for the given review id : {}", reviewId);
        Review review=reviewRepository.findById(reviewId)
                .orElseThrow(()->new ReviewNotFoundException("Review not found with id "+reviewId));
        reviewRepository.delete(review);
    }

    private ReviewResponse mapToResponse(Review review){
        return new ReviewResponse(
                review.getReviewId(),
                review.getMovieId(),
                review.getReviewerName(),
                review.getRating(),
                review.getComments(),
                review.getCreatedDate()
        );
    }

    public ReviewResponse movieFallback(ReviewRequest reviewRequest, Exception ex){
        logger.error("Movie Service unavailable. Reason : {}", ex.getMessage());
        throw new RuntimeException("Movie service is unavailable.");
    }
}

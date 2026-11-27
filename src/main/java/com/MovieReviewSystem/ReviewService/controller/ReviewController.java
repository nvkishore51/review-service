package com.MovieReviewSystem.ReviewService.controller;

import com.MovieReviewSystem.ReviewService.dto.ReviewRequest;
import com.MovieReviewSystem.ReviewService.dto.ReviewResponse;
import com.MovieReviewSystem.ReviewService.dto.ServiceStatus;
import com.MovieReviewSystem.ReviewService.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/review")
@RequiredArgsConstructor
public class ReviewController {
    private static final Logger logger= LogManager.getLogger(ReviewController.class);

    private final ReviewService reviewService;

    @GetMapping("/status")
    public ResponseEntity<ServiceStatus> status(){
        logger.info("Checking the review service status.");
        ServiceStatus serviceStatus=new ServiceStatus(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "STATUS : Service is up and running."
        );
        logger.info("Review service status is :: {}", serviceStatus.message());
        return ResponseEntity.status(HttpStatus.OK).body(serviceStatus);
    }

    @PostMapping("/comment")
    public ResponseEntity<ReviewResponse> createReview(@Valid @RequestBody ReviewRequest reviewRequest){
        logger.info("Calling the review service to create the review.");
        System.out.println(System.getProperty("user.dir"));
        return ResponseEntity.status(HttpStatus.CREATED).body(reviewService.createReview(reviewRequest));
    }

    @GetMapping("/fetchAllComments")
    public List<ReviewResponse> getAllReviews(){
        logger.info("Calling the review service to fetch all the review.");
        return reviewService.getAllReviews();
    }

    @GetMapping("/fetchByReview/{reviewId}")
    public ReviewResponse getReviewByReviewId(@PathVariable Long reviewId){
        logger.info("Calling the review service to fetch the review for the provided review id : {}",reviewId);
        return reviewService.getReview(reviewId);
    }

    @GetMapping("/fetchByMovie/{movieId}")
    public List<ReviewResponse> getReviewByMovieId(@PathVariable Long movieId){
        logger.info("Calling the review service to fetch the review for the provided movie id : {}",movieId);
        return reviewService.getReviewsByMovie(movieId);
    }

    @DeleteMapping("/deleteReview/{reviewId}")
    public ResponseEntity<Void> DeleteReview(@PathVariable Long reviewId){
        logger.info("Calling the review service to delete the review for the provided review id : {}",reviewId);
        reviewService.deleteReview(reviewId);
        return ResponseEntity.noContent().build();
    }

}

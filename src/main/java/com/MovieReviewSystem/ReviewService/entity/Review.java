package com.MovieReviewSystem.ReviewService.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="MVRS_REVIEWS")
@Getter
@Setter
@RequiredArgsConstructor
//@NoArgsConstructor
public class Review {

    @Column(name="REVIEW_ID")
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MVRS_REVIEWS_SEQUENCE")
    @SequenceGenerator(name="MVRS_REVIEWS_SEQUENCE", sequenceName = "MVRS_REVIEWS_SEQUENCE", allocationSize = 1)
    private Long reviewId;

    @Column(name="MOVIE_ID")
    private Long movieId;

    @Column(name="REVIEWER_NAME")
    private String reviewerName;

    @Column(name="RATING")
    private Long rating;

    @Column(name="COMMENTS")
    private String comments;

    @Column(name="CREATED_DATE")
    private LocalDateTime createdDate;
}

package com.parkshare.service;

import java.util.List;

import com.parkshare.dto.ReviewRequestDTO;
import com.parkshare.dto.ReviewResponseDTO;

public interface ReviewService {

    ReviewResponseDTO addReview(ReviewRequestDTO request);

    List<ReviewResponseDTO> getAllReviews();

    ReviewResponseDTO getReviewById(Long id);

    ReviewResponseDTO updateReview(Long id, ReviewRequestDTO request);

    void deleteReview(Long id);
}
package com.parkshare.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.parkshare.dto.ReviewRequestDTO;
import com.parkshare.dto.ReviewResponseDTO;
import com.parkshare.entity.ParkingSpace;
import com.parkshare.entity.Review;
import com.parkshare.entity.User;
import com.parkshare.repository.ParkingSpaceRepository;
import com.parkshare.repository.ReviewRepository;
import com.parkshare.repository.UserRepository;


@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ParkingSpaceRepository parkingSpaceRepository;

    public ReviewServiceImpl(
            ReviewRepository reviewRepository,
            UserRepository userRepository,
            ParkingSpaceRepository parkingSpaceRepository) {

        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.parkingSpaceRepository = parkingSpaceRepository;
    }

    @Override
    @Transactional
    public ReviewResponseDTO addReview(ReviewRequestDTO request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        ParkingSpace parkingSpace = parkingSpaceRepository
                .findById(request.getParkingSpaceId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Parking space not found"));

        Review review = new Review();

        review.setUser(user);
        review.setParkingSpace(parkingSpace);
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setCreatedAt(LocalDateTime.now());

        Review savedReview = reviewRepository.save(review);

        return convertToResponse(savedReview);
    }

    @Override
    public List<ReviewResponseDTO> getAllReviews() {

        return reviewRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public ReviewResponseDTO getReviewById(Long id) {

        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Review not found"));

        return convertToResponse(review);
    }

    @Override
    @Transactional
    public ReviewResponseDTO updateReview(
            Long id, ReviewRequestDTO request) {

        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Review not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        ParkingSpace parkingSpace = parkingSpaceRepository
                .findById(request.getParkingSpaceId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Parking space not found"));

        review.setUser(user);
        review.setParkingSpace(parkingSpace);
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setUpdatedAt(LocalDateTime.now());

        Review updatedReview = reviewRepository.save(review);

        return convertToResponse(updatedReview);
    }

    @Override
    public void deleteReview(Long id) {

        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Review not found"));

        reviewRepository.delete(review);
    }

    private ReviewResponseDTO convertToResponse(Review review) {

        return new ReviewResponseDTO(
                review.getId(),
                review.getUser().getId(),
                review.getParkingSpace().getId(),
                review.getRating(),
                review.getComment(),
                review.getCreatedAt(),
                review.getUpdatedAt()
        );
    }
}
package com.parkshare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parkshare.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

}
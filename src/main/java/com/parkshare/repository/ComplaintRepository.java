package com.parkshare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parkshare.entity.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

}
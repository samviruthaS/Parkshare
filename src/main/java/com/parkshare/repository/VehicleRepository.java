package com.parkshare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.parkshare.entity.Vehicle;

public interface VehicleRepository
        extends JpaRepository<Vehicle, Long> {
}
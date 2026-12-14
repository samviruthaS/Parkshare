
package com.parkshare.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.parkshare.dto.ParkingSpaceRequestDTO;
import com.parkshare.dto.ParkingSpaceResponseDTO;
import com.parkshare.entity.ParkingSpace;
import com.parkshare.entity.User;
import com.parkshare.repository.ParkingSpaceRepository;
import com.parkshare.repository.UserRepository;

@Service
public class ParkingSpaceServicelmpl implements ParkingSpaceService {

    private final ParkingSpaceRepository parkingSpaceRepository;
    private final UserRepository userRepository;

    public ParkingSpaceServicelmpl(
            ParkingSpaceRepository parkingSpaceRepository,
            UserRepository userRepository) {

        this.parkingSpaceRepository = parkingSpaceRepository;
        this.userRepository = userRepository;
    }

    // ADD PARKING SPACE
    @Override
    public ParkingSpaceResponseDTO addParkingSpace(
            Long ownerId, ParkingSpaceRequestDTO request) {

        User owner = userRepository.findById(ownerId)
                .orElseThrow(() ->
                    new RuntimeException("Owner not found"));

        ParkingSpace space = new ParkingSpace();

        space.setOwner(owner);
        space.setParkingName(request.getParkingName());
        space.setAddress(request.getAddress());
        space.setDescription(request.getDescription());
        space.setPricePerHour(request.getPricePerHour());
        space.setImageUrl(request.getImageUrl());
        space.setAvailable(true);

        ParkingSpace saved = parkingSpaceRepository.save(space);

        return convertToResponse(saved);
    }

    // GET ALL PARKING SPACES
    @Override
    public List<ParkingSpaceResponseDTO> getAllParkingSpaces() {

        return parkingSpaceRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // GET PARKING SPACE BY ID
    @Override
    public ParkingSpaceResponseDTO getParkingSpaceById(Long id) {

        ParkingSpace space = parkingSpaceRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Parking space not found"));

        return convertToResponse(space);
    }

    // UPDATE PARKING SPACE
    @Override
    public ParkingSpaceResponseDTO updateParkingSpace(
            Long id, ParkingSpaceRequestDTO request) {

        ParkingSpace space = parkingSpaceRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Parking space not found"));

        space.setParkingName(request.getParkingName());
        space.setAddress(request.getAddress());
        space.setDescription(request.getDescription());
        space.setPricePerHour(request.getPricePerHour());
        space.setImageUrl(request.getImageUrl());

        ParkingSpace updated = parkingSpaceRepository.save(space);

        return convertToResponse(updated);
    }

    // DELETE PARKING SPACE
    @Override
    public void deleteParkingSpace(Long id) {

        ParkingSpace space = parkingSpaceRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Parking space not found"));

        parkingSpaceRepository.delete(space);
    }

    // CONVERT ENTITY TO RESPONSE DTO
    private ParkingSpaceResponseDTO convertToResponse(
            ParkingSpace space) {

        ParkingSpaceResponseDTO response =
                new ParkingSpaceResponseDTO();

        response.setId(space.getId());

        response.setOwnerId(
                space.getOwner() != null
                ? space.getOwner().getId()
                : null);

        response.setParkingName(space.getParkingName());
        response.setAddress(space.getAddress());
        response.setDescription(space.getDescription());
        response.setPricePerHour(space.getPricePerHour());
        response.setAvailable(space.getAvailable());
        response.setImageUrl(space.getImageUrl());

        return response;
    }
}

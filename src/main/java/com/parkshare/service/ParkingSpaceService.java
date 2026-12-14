
package com.parkshare.service;

import java.util.List;

import com.parkshare.dto.ParkingSpaceRequestDTO;
import com.parkshare.dto.ParkingSpaceResponseDTO;

public interface ParkingSpaceService {

    ParkingSpaceResponseDTO addParkingSpace(
            Long ownerId,
            ParkingSpaceRequestDTO request);

    List<ParkingSpaceResponseDTO> getAllParkingSpaces();

    ParkingSpaceResponseDTO getParkingSpaceById(Long id);

    ParkingSpaceResponseDTO updateParkingSpace(
            Long id, ParkingSpaceRequestDTO request);

    void deleteParkingSpace(Long id);
}

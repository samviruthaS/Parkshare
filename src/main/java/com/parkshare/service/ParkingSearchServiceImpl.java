
package com.parkshare.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.parkshare.dto.SearchParkingRequestDTO;
import com.parkshare.dto.ParkingSearchResponseDTO;
import com.parkshare.entity.ParkingSpace;
import com.parkshare.repository.ParkingSpaceRepository;

@Service
public class ParkingSearchServiceImpl implements ParkingSearchService {

    private final ParkingSpaceRepository parkingSpaceRepository;

    public ParkingSearchServiceImpl(
            ParkingSpaceRepository parkingSpaceRepository) {
        this.parkingSpaceRepository = parkingSpaceRepository;
    }

    @Override
    public List<ParkingSearchResponseDTO> searchParking(
            SearchParkingRequestDTO request) {

        List<ParkingSpace> parkingSpaces =
                parkingSpaceRepository.findAll();

        return parkingSpaces.stream()

                .filter(space ->
                        Boolean.TRUE.equals(space.getAvailable()))

                .filter(space ->
                        request.getMinPrice() == null ||
                        space.getPricePerHour().compareTo(
                                request.getMinPrice()) >= 0)

                .filter(space ->
                        request.getMaxPrice() == null ||
                        space.getPricePerHour().compareTo(
                                request.getMaxPrice()) <= 0)

                .map(this::convertToResponse)

                .collect(Collectors.toList());
    }

    private ParkingSearchResponseDTO convertToResponse(
            ParkingSpace space) {

        ParkingSearchResponseDTO response =
                new ParkingSearchResponseDTO();

        response.setId(space.getId());
        response.setTitle(space.getParkingName());
        response.setAddress(space.getAddress());
        response.setPricePerHour(space.getPricePerHour());
        response.setAvailable(space.getAvailable());
        response.setImageUrl(space.getImageUrl());

        return response;
    }
}

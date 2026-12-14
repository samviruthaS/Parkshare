package com.parkshare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.parkshare.dto.SearchParkingRequestDTO;
import com.parkshare.dto.ParkingSearchResponseDTO;
import com.parkshare.service.ParkingSearchService;

@RestController
@RequestMapping("/api/parking-search")
public class ParkingSearchController {

    private final ParkingSearchService parkingSearchService;

    public ParkingSearchController(
            ParkingSearchService parkingSearchService) {

        this.parkingSearchService = parkingSearchService;
    }

    @PostMapping("/search")
    public ResponseEntity<List<ParkingSearchResponseDTO>> searchParking(
            @Valid @RequestBody SearchParkingRequestDTO request) {

        List<ParkingSearchResponseDTO> response =
                parkingSearchService.searchParking(request);

        return ResponseEntity.ok(response);
    }
}
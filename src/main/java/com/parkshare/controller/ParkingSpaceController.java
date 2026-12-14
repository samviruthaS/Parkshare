
package com.parkshare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.parkshare.dto.ParkingSpaceRequestDTO;
import com.parkshare.dto.ParkingSpaceResponseDTO;
import com.parkshare.service.ParkingSpaceService;

@RestController
@RequestMapping("/api/parking-spaces")
@CrossOrigin(origins = "*")
public class ParkingSpaceController {

    private final ParkingSpaceService parkingSpaceService;

    public ParkingSpaceController(
            ParkingSpaceService parkingSpaceService) {

        this.parkingSpaceService = parkingSpaceService;
    }

    // ADD PARKING SPACE
    @PostMapping("/add")
    public ResponseEntity<ParkingSpaceResponseDTO> addParkingSpace(
            @RequestParam Long ownerId,
            @RequestBody ParkingSpaceRequestDTO request) {

        return ResponseEntity.ok(
                parkingSpaceService.addParkingSpace(ownerId, request));
    }

    // GET ALL PARKING SPACES
    @GetMapping("/all")
    public ResponseEntity<List<ParkingSpaceResponseDTO>> getAllParkingSpaces() {

        return ResponseEntity.ok(
                parkingSpaceService.getAllParkingSpaces());
    }

    // GET PARKING SPACE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ParkingSpaceResponseDTO> getParkingSpaceById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                parkingSpaceService.getParkingSpaceById(id));
    }

    // UPDATE PARKING SPACE
    @PutMapping("/update/{id}")
    public ResponseEntity<ParkingSpaceResponseDTO> updateParkingSpace(
            @PathVariable Long id,
            @RequestBody ParkingSpaceRequestDTO request) {

        return ResponseEntity.ok(
                parkingSpaceService.updateParkingSpace(id, request));
    }

    // DELETE PARKING SPACE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteParkingSpace(
            @PathVariable Long id) {

        parkingSpaceService.deleteParkingSpace(id);

        return ResponseEntity.ok(
                "Parking space deleted successfully");
    }
}

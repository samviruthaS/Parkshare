package com.parkshare.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.parkshare.dto.ComplaintRequestDTO;
import com.parkshare.dto.ComplaintResponseDTO;
import com.parkshare.service.ComplaintService;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @PostMapping("/add")
    public ResponseEntity<ComplaintResponseDTO> addComplaint(
            @Valid @RequestBody ComplaintRequestDTO request) {

        ComplaintResponseDTO response =
                complaintService.addComplaint(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ComplaintResponseDTO>> getAllComplaints() {

        List<ComplaintResponseDTO> response =
                complaintService.getAllComplaints();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComplaintResponseDTO> getComplaintById(
            @PathVariable Long id) {

        ComplaintResponseDTO response =
                complaintService.getComplaintById(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ComplaintResponseDTO> updateComplaint(
            @PathVariable Long id,
            @Valid @RequestBody ComplaintRequestDTO request) {

        ComplaintResponseDTO response =
                complaintService.updateComplaint(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteComplaint(
            @PathVariable Long id) {

        complaintService.deleteComplaint(id);

        return ResponseEntity.ok("Complaint deleted successfully");
    }
}
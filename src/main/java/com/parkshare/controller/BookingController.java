
package com.parkshare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.parkshare.dto.BookingRequestDTO;
import com.parkshare.dto.BookingResponseDTO;
import com.parkshare.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // CREATE BOOKING
    @PostMapping("/add")
    public ResponseEntity<BookingResponseDTO> createBooking(
            @RequestParam Long userId,
            @RequestBody BookingRequestDTO request) {

        return ResponseEntity.ok(
                bookingService.createBooking(userId, request));
    }

    // GET ALL BOOKINGS
    @GetMapping("/all")
    public ResponseEntity<List<BookingResponseDTO>> getAllBookings() {

        return ResponseEntity.ok(
                bookingService.getAllBookings());
    }

    // GET BOOKING BY ID
    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingResponseDTO> getBookingById(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                bookingService.getBookingById(bookingId));
    }

    // GET BOOKINGS BY USER
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByUser(userId));
    }

    // CANCEL BOOKING
    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<BookingResponseDTO> cancelBooking(
            @PathVariable Long bookingId,
            @RequestParam Long userId) {

        return ResponseEntity.ok(
                bookingService.cancelBooking(bookingId, userId));
    }

    // APPROVE BOOKING
    @PutMapping("/{bookingId}/approve")
    public ResponseEntity<BookingResponseDTO> approveBooking(
            @PathVariable Long bookingId,
            @RequestParam Long ownerId) {

        return ResponseEntity.ok(
                bookingService.approveBooking(bookingId, ownerId));
    }

    // REJECT BOOKING
    @PutMapping("/{bookingId}/reject")
    public ResponseEntity<BookingResponseDTO> rejectBooking(
            @PathVariable Long bookingId,
            @RequestParam Long ownerId) {

        return ResponseEntity.ok(
                bookingService.rejectBooking(bookingId, ownerId));
    }
}

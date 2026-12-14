
package com.parkshare.service;

import java.util.List;

import com.parkshare.dto.BookingRequestDTO;
import com.parkshare.dto.BookingResponseDTO;

public interface BookingService {

    BookingResponseDTO createBooking(Long userId, BookingRequestDTO request);

    BookingResponseDTO cancelBooking(Long bookingId, Long userId);

    BookingResponseDTO approveBooking(Long bookingId, Long ownerId);

    BookingResponseDTO rejectBooking(Long bookingId, Long ownerId);

    BookingResponseDTO getBookingById(Long bookingId);

    List<BookingResponseDTO> getBookingsByUser(Long userId);

    List<BookingResponseDTO> getAllBookings();
}


package com.parkshare.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.parkshare.dto.BookingRequestDTO;
import com.parkshare.dto.BookingResponseDTO;
import com.parkshare.entity.Booking;
import com.parkshare.entity.ParkingSpace;
import com.parkshare.entity.User;
import com.parkshare.entity.Vehicle;
import com.parkshare.enums.BookingStatus;
import com.parkshare.repository.BookingRepository;
import com.parkshare.repository.ParkingSpaceRepository;
import com.parkshare.repository.UserRepository;
import com.parkshare.repository.VehicleRepository;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ParkingSpaceRepository parkingSpaceRepository;
    private final VehicleRepository vehicleRepository;

    public BookingServiceImpl(
            BookingRepository bookingRepository,
            UserRepository userRepository,
            ParkingSpaceRepository parkingSpaceRepository,
            VehicleRepository vehicleRepository) {

        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.parkingSpaceRepository = parkingSpaceRepository;
        this.vehicleRepository = vehicleRepository;
    }

    // CREATE BOOKING
    @Override
    public BookingResponseDTO createBooking(
            Long userId, BookingRequestDTO request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ParkingSpace parkingSpace = parkingSpaceRepository
                .findById(request.getParkingSpaceId())
                .orElseThrow(() -> new RuntimeException("Parking space not found"));

        Vehicle vehicle = vehicleRepository
                .findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        LocalDateTime start = request.getStartDateTime();
        LocalDateTime end = request.getEndDateTime();

        if (start == null || end == null || !end.isAfter(start)) {
            throw new RuntimeException("Invalid booking date or time");
        }

        if (Boolean.FALSE.equals(parkingSpace.getAvailable())) {
            throw new RuntimeException("Parking space is not available");
        }

        // Check vehicle belongs to the booking user
        if (vehicle.getUserId() == null ||
                !vehicle.getUserId().equals(userId)) {
            throw new RuntimeException("Vehicle does not belong to this user");
        }

        // Check booking time conflict
        List<Booking> existingBookings =
                bookingRepository.findByParkingSpaceId(parkingSpace.getId());

        for (Booking existing : existingBookings) {

            if (existing.getBookingStatus() != BookingStatus.CANCELLED &&
                existing.getBookingStatus() != BookingStatus.REJECTED) {

                boolean overlap =
                        start.isBefore(existing.getEndDateTime()) &&
                        end.isAfter(existing.getStartDateTime());

                if (overlap) {
                    throw new RuntimeException(
                            "Parking space is already booked for this time");
                }
            }
        }

        // Calculate total amount
        long minutes = Duration.between(start, end).toMinutes();

        BigDecimal hours = BigDecimal.valueOf(minutes)
                .divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);

        BigDecimal totalAmount =
                parkingSpace.getPricePerHour().multiply(hours);

        Booking booking = new Booking();

        booking.setUser(user);
        booking.setParkingSpace(parkingSpace);
        booking.setVehicle(vehicle);
        booking.setStartDateTime(start);
        booking.setEndDateTime(end);
        booking.setTotalAmount(totalAmount);
        booking.setBookingStatus(BookingStatus.PENDING);
        booking.setCreatedAt(LocalDateTime.now());

        Booking savedBooking = bookingRepository.save(booking);

        return convertToResponse(savedBooking);
    }

    // CANCEL BOOKING
    @Override
    public BookingResponseDTO cancelBooking(Long bookingId, Long userId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getUser().getId().equals(userId)) {
            throw new RuntimeException("You cannot cancel this booking");
        }

        if (booking.getBookingStatus() == BookingStatus.CANCELLED ||
            booking.getBookingStatus() == BookingStatus.REJECTED ||
            booking.getBookingStatus() == BookingStatus.COMPLETED) {
            throw new RuntimeException("Booking cannot be cancelled");
        }

        booking.setBookingStatus(BookingStatus.CANCELLED);

        return convertToResponse(bookingRepository.save(booking));
    }

    // APPROVE BOOKING
    @Override
    public BookingResponseDTO approveBooking(Long bookingId, Long ownerId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getParkingSpace().getOwner() == null ||
            !booking.getParkingSpace().getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("Only parking owner can approve booking");
        }

        if (booking.getBookingStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Only pending bookings can be approved");
        }

        booking.setBookingStatus(BookingStatus.APPROVED);

        return convertToResponse(bookingRepository.save(booking));
    }

    // REJECT BOOKING
    @Override
    public BookingResponseDTO rejectBooking(Long bookingId, Long ownerId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getParkingSpace().getOwner() == null ||
            !booking.getParkingSpace().getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("Only parking owner can reject booking");
        }

        if (booking.getBookingStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Only pending bookings can be rejected");
        }

        booking.setBookingStatus(BookingStatus.REJECTED);

        return convertToResponse(bookingRepository.save(booking));
    }

    // GET BOOKING BY ID
    @Override
    @Transactional(readOnly = true)
    public BookingResponseDTO getBookingById(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        return convertToResponse(booking);
    }

    // GET BOOKINGS BY USER
    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getBookingsByUser(Long userId) {

        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found");
        }

        return bookingRepository.findByUserId(userId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // GET ALL BOOKINGS
    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // ENTITY TO RESPONSE DTO
    private BookingResponseDTO convertToResponse(Booking booking) {

        BookingResponseDTO response = new BookingResponseDTO();

        response.setId(booking.getId());
        response.setUserId(booking.getUser().getId());
        response.setParkingSpaceId(booking.getParkingSpace().getId());
        response.setVehicleId(booking.getVehicle().getId());
        response.setStartDateTime(booking.getStartDateTime());
        response.setEndDateTime(booking.getEndDateTime());
        response.setTotalAmount(booking.getTotalAmount());
        response.setBookingStatus(booking.getBookingStatus());
        response.setCreatedAt(booking.getCreatedAt());

        return response;
    }
}

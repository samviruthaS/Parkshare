
package com.parkshare.mapper;

import org.springframework.stereotype.Component;

import com.parkshare.entity.User;
import com.parkshare.entity.ParkingSpace;
import com.parkshare.entity.Booking;
import com.parkshare.entity.Vehicle;
import com.parkshare.entity.Payment;
import com.parkshare.entity.Review;
import com.parkshare.entity.Complaint;

import com.parkshare.dto.UserResponseDTO;
import com.parkshare.dto.ParkingSpaceResponseDTO;
import com.parkshare.dto.BookingResponseDTO;
import com.parkshare.dto.VehicleResponseDTO;
import com.parkshare.dto.PaymentResponseDTO;
import com.parkshare.dto.ReviewResponseDTO;
import com.parkshare.dto.ComplaintResponseDTO;
import com.parkshare.dto.ParkingSearchResponseDTO;

@Component
public class DTOMapper {

    public UserResponseDTO toUserResponseDTO(User user) {

        return new UserResponseDTO(
            user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getPhoneNumber(),
            user.getRole()
        );
    }

    public ParkingSpaceResponseDTO toParkingSpaceResponseDTO(
            ParkingSpace space) {

        ParkingSpaceResponseDTO response =
                new ParkingSpaceResponseDTO();

        response.setId(space.getId());

        response.setOwnerId(
            space.getOwner() != null
                ? space.getOwner().getId() : null
        );

        response.setParkingName(space.getParkingName());
        response.setAddress(space.getAddress());
        response.setDescription(space.getDescription());
        response.setPricePerHour(space.getPricePerHour());
        response.setAvailable(space.getAvailable());
        response.setImageUrl(space.getImageUrl());
        response.setCreatedAt(space.getCreatedAt());
        response.setUpdatedAt(space.getUpdatedAt());

        return response;
    }

    public BookingResponseDTO toBookingResponseDTO(
            Booking booking) {

        BookingResponseDTO response =
                new BookingResponseDTO();

        response.setId(booking.getId());
        response.setUserId(booking.getUser().getId());
        response.setParkingSpaceId(
            booking.getParkingSpace().getId()
        );
        response.setVehicleId(booking.getVehicle().getId());
        response.setStartDateTime(booking.getStartDateTime());
        response.setEndDateTime(booking.getEndDateTime());
        response.setTotalAmount(booking.getTotalAmount());
        response.setBookingStatus(booking.getBookingStatus());
        response.setCreatedAt(booking.getCreatedAt());

        return response;
    }

    public VehicleResponseDTO toVehicleResponseDTO(
            Vehicle vehicle) {

        VehicleResponseDTO response =
                new VehicleResponseDTO();

        response.setId(vehicle.getId());
        response.setVehicleNumber(vehicle.getVehicleNumber());
        response.setVehicleName(vehicle.getVehicleName());
        response.setVehicleModel(vehicle.getVehicleModel());
        response.setVehicleColor(vehicle.getVehicleColor());
        response.setVehicleType(vehicle.getVehicleType());
        response.setUserId(vehicle.getUserId());

        return response;
    }

    public PaymentResponseDTO toPaymentResponseDTO(
            Payment payment) {

        PaymentResponseDTO response =
                new PaymentResponseDTO();

        response.setId(payment.getId());
        response.setBookingId(payment.getBooking().getId());
        response.setAmount(payment.getAmount());
        response.setPaymentMethod(payment.getPaymentMethod());
        response.setPaymentStatus(payment.getPaymentStatus());
        response.setTransactionId(payment.getTransactionId());
        response.setPaymentDate(payment.getPaymentDate());
        response.setCreatedAt(payment.getCreatedAt());

        return response;
    }

    public ReviewResponseDTO toReviewResponseDTO(
            Review review) {

        return new ReviewResponseDTO(
            review.getId(),
            review.getUser().getId(),
            review.getParkingSpace().getId(),
            review.getRating(),
            review.getComment(),
            review.getCreatedAt(),
            review.getUpdatedAt()
        );
    }

    public ComplaintResponseDTO toComplaintResponseDTO(
            Complaint complaint) {

        return new ComplaintResponseDTO(
            complaint.getId(),
            complaint.getUser().getId(),
            complaint.getBooking().getId(),
            complaint.getSubject(),
            complaint.getDescription(),
            complaint.getComplaintStatus(),
            complaint.getAdminResponse(),
            complaint.getCreatedAt(),
            complaint.getUpdatedAt()
        );
    }

}

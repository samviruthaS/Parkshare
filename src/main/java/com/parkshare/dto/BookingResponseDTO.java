
package com.parkshare.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.parkshare.enums.BookingStatus;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDTO {

    private Long id;

    private Long userId;

    private Long parkingSpaceId;

    private Long vehicleId;

    private LocalDateTime startDateTime;

    private LocalDateTime endDateTime;

    private BigDecimal totalAmount;

    private BookingStatus bookingStatus;

    private LocalDateTime createdAt;
}


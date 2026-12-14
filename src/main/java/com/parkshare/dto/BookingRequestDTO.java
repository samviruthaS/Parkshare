package com.parkshare.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDTO {

    private Long parkingSpaceId;

    private Long vehicleId;

    private LocalDateTime startDateTime;

    private LocalDateTime endDateTime;
}
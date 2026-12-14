package com.parkshare.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.parkshare.enums.VehicleType;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SearchParkingRequestDTO {

    private String city;

    private String area;

    private VehicleType vehicleType;

    private BigDecimal minPrice;

    private BigDecimal maxPrice;

    private LocalDateTime startDateTime;

    private LocalDateTime endDateTime;
}
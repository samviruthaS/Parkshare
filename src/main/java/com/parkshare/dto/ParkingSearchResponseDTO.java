package com.parkshare.dto;

import java.math.BigDecimal;

import com.parkshare.enums.VehicleType;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSearchResponseDTO {

    private Long id;

    private String title;

    private String address;

    private String area;

    private String city;

    private VehicleType vehicleType;

    private BigDecimal pricePerHour;

    private BigDecimal pricePerDay;

    private Boolean available;

    private String imageUrl;
}
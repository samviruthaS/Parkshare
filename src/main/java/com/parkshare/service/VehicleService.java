package com.parkshare.service;

import java.util.List;

import com.parkshare.dto.VehicleRequestDTO;
import com.parkshare.dto.VehicleResponseDTO;

public interface VehicleService {

    VehicleResponseDTO addVehicle(VehicleRequestDTO request);

    List<VehicleResponseDTO> getAllVehicles();

    VehicleResponseDTO getVehicleById(Long id);

    VehicleResponseDTO updateVehicle(Long id, VehicleRequestDTO request);

    void deleteVehicle(Long id);
}
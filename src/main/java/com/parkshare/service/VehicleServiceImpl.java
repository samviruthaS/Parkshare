 package com.parkshare.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.parkshare.dto.VehicleRequestDTO;
import com.parkshare.dto.VehicleResponseDTO;
import com.parkshare.entity.Vehicle;
import com.parkshare.repository.VehicleRepository;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public VehicleResponseDTO addVehicle(VehicleRequestDTO request) {

        Vehicle vehicle = new Vehicle();

        vehicle.setVehicleNumber(request.getVehicleNumber());
        vehicle.setVehicleName(request.getVehicleName());
        vehicle.setVehicleModel(request.getVehicleModel());
        vehicle.setVehicleColor(request.getVehicleColor());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setUserId(request.getUserId());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return convertToDTO(savedVehicle);
    }

    @Override
    public List<VehicleResponseDTO> getAllVehicles() {

        return vehicleRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public VehicleResponseDTO getVehicleById(Long id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        return convertToDTO(vehicle);
    }

    @Override
    public VehicleResponseDTO updateVehicle(Long id, VehicleRequestDTO request) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        vehicle.setVehicleNumber(request.getVehicleNumber());
        vehicle.setVehicleName(request.getVehicleName());
        vehicle.setVehicleModel(request.getVehicleModel());
        vehicle.setVehicleColor(request.getVehicleColor());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setUserId(request.getUserId());

        Vehicle updatedVehicle = vehicleRepository.save(vehicle);

        return convertToDTO(updatedVehicle);
    }

    @Override
    public void deleteVehicle(Long id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        vehicleRepository.delete(vehicle);
    }

    private VehicleResponseDTO convertToDTO(Vehicle vehicle) {

        VehicleResponseDTO response = new VehicleResponseDTO();

        response.setId(vehicle.getId());
        response.setVehicleNumber(vehicle.getVehicleNumber());
        response.setVehicleName(vehicle.getVehicleName());
        response.setVehicleModel(vehicle.getVehicleModel());
        response.setVehicleColor(vehicle.getVehicleColor());
        response.setVehicleType(vehicle.getVehicleType());
        response.setUserId(vehicle.getUserId());

        return response;
    }
}
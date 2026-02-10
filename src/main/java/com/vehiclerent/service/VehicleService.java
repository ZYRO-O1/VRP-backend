package com.vehiclerent.service;

import com.vehiclerent.dto.request.VehicleRequest;
import com.vehiclerent.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehicleService {
    
    private final VehicleRepository vehicleRepository;

    public Object getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Object getVehicleById(Long id) {
        return vehicleRepository.findById(id);
    }

    public Object createVehicle(VehicleRequest request) {
        // TODO: Implement vehicle creation
        return null;
    }

    public Object updateVehicle(Long id, VehicleRequest request) {
        // TODO: Implement vehicle update
        return null;
    }

    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
    }
}

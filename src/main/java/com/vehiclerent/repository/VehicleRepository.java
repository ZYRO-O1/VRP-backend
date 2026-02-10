package com.vehiclerent.repository;

import com.vehiclerent.model.Vehicle;
import com.vehiclerent.model.VehicleStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByStatus(VehicleStatus status);
    List<Vehicle> findByOwnerId(Long ownerId);
}

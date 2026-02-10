package com.vehiclerent.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles")
@Data
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    private String vehicleType;
    private String brand;
    private String model;
    private String vehicleNumber;
    private BigDecimal rentalPricePerDay;
    private BigDecimal rentalPricePerHour;
    private Boolean driverAvailable;
    private BigDecimal driverSalary;
    private String description;

    @Enumerated(EnumType.STRING)
    private VehicleStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

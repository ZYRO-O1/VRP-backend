package com.vehiclerent.dto.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class VehicleRequest {
    private String vehicleType;
    private String brand;
    private String model;
    private String vehicleNumber;
    private BigDecimal rentalPricePerDay;
    private BigDecimal rentalPricePerHour;
    private Boolean driverAvailable;
    private BigDecimal driverSalary;
    private String description;
}

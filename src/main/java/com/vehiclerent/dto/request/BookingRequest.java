package com.vehiclerent.dto.request;

import lombok.Data;
import java.time.LocalDate;

@Data
public class BookingRequest {
    private Long vehicleId;
    private Long customerId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean withDriver;
}

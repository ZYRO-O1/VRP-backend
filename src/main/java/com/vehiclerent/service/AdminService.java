package com.vehiclerent.service;

import com.vehiclerent.repository.BookingRepository;
import com.vehiclerent.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {
    
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;

    public Object getAllUsers() {
        return userRepository.findAll();
    }

    public Object approveUser(Long id) {
        // TODO: Implement user approval
        return null;
    }

    public Object suspendUser(Long id) {
        // TODO: Implement user suspension
        return null;
    }

    public Object getAllBookings() {
        return bookingRepository.findAll();
    }
}

package org.example.vehiclerentalmanagementsystem.service;

import org.example.vehiclerentalmanagementsystem.dto.BookingRequestDTO;
import org.example.vehiclerentalmanagementsystem.dto.BookingResponseDTO;

import java.util.List;

public interface BookingService {
    BookingResponseDTO createBooking(BookingRequestDTO bookingRequestDTO);
    List<BookingResponseDTO> getAllBookings();
}

package org.example.vehiclerentalmanagementsystem.service.impl;

import org.example.vehiclerentalmanagementsystem.dto.BookingRequestDTO;
import org.example.vehiclerentalmanagementsystem.dto.BookingResponseDTO;
import org.example.vehiclerentalmanagementsystem.entity.Booking;
import org.example.vehiclerentalmanagementsystem.entity.BookingStatus;
import org.example.vehiclerentalmanagementsystem.entity.User;
import org.example.vehiclerentalmanagementsystem.entity.Vehicle;
import org.example.vehiclerentalmanagementsystem.mapper.BookingMapper;
import org.example.vehiclerentalmanagementsystem.repository.BookingRepository;
import org.example.vehiclerentalmanagementsystem.repository.UserRepository;
import org.example.vehiclerentalmanagementsystem.repository.VehicleRepository;
import org.example.vehiclerentalmanagementsystem.service.BookingService;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;
    private final BookingMapper bookingMapper;

    public BookingServiceImpl(BookingRepository bookingRepository, UserRepository userRepository, VehicleRepository vehicleRepository, BookingMapper bookingMapper) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.vehicleRepository = vehicleRepository;
        this.bookingMapper = bookingMapper;
    }

    @Override
    public BookingResponseDTO createBooking(BookingRequestDTO bookingRequestDTO) {
        User user = userRepository.findById(bookingRequestDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Vehicle vehicle = vehicleRepository.findById(bookingRequestDTO.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        List<Booking> overlappingBookings = bookingRepository.findByVehicleIdAndStartDateBeforeAndEndDateAfter(
                vehicle.getId(), bookingRequestDTO.getEndDate(), bookingRequestDTO.getStartDate());

        if (!overlappingBookings.isEmpty()) {
            throw new RuntimeException("Vehicle is not available for the selected dates");
        }

        Booking booking = bookingMapper.toEntity(bookingRequestDTO);
        booking.setUser(user);
        booking.setVehicle(vehicle);
        booking.setStatus(BookingStatus.PENDING);

        long days = ChronoUnit.DAYS.between(booking.getStartDate(), booking.getEndDate());
        booking.setTotalDays((int) days);
        booking.setTotalPrice(days * vehicle.getPricePerDay());

        Booking savedBooking = bookingRepository.save(booking);

        return bookingMapper.toDTO(savedBooking);
    }

    @Override
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAll().stream()
                .map(bookingMapper::toDTO)
                .collect(Collectors.toList());
    }
}

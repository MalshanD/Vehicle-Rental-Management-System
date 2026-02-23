package org.example.vehiclerentalmanagementsystem.dto;

import lombok.Data;
import org.example.vehiclerentalmanagementsystem.entity.BookingStatus;
import java.time.LocalDate;

@Data
public class BookingResponseDTO {
    private Long id;
    private Long userId;
    private String userName;
    private Long vehicleId;
    private String vehicleName;
    private LocalDate startDate;
    private LocalDate endDate;
    private int totalDays;
    private double totalPrice;
    private BookingStatus status;
}

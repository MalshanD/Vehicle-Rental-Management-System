package org.example.vehiclerentalmanagementsystem.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class BookingRequestDTO {
    private Long userId;
    private Long vehicleId;
    private LocalDate startDate;
    private LocalDate endDate;
}

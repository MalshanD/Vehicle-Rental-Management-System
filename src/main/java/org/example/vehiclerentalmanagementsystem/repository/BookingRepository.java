package org.example.vehiclerentalmanagementsystem.repository;

import org.example.vehiclerentalmanagementsystem.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByVehicleIdAndStartDateBeforeAndEndDateAfter(Long vehicleId, LocalDate endDate, LocalDate startDate);
}

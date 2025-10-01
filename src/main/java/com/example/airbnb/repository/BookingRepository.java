package com.example.airbnb.repository;

import com.example.airbnb.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Query("SELECT CASE WHEN COUNT(b) > 0 THEN TRUE ELSE FALSE END " +
            "FROM Booking b WHERE b.house.id = :houseId " +
            "AND b.startDate < :endDate " +
            "AND b.endDate > :startDate")
    boolean existsOverlappingBooking(@Param("houseId") Long houseId,
                                     @Param("startDate") LocalDateTime startDate,
                                     @Param("endDate") LocalDateTime endDate);

    List<Booking> findByRenterId(String id);
}
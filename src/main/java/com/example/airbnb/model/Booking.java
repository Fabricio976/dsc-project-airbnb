package com.example.airbnb.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private House house;

    @ManyToOne
    private Usuario renter;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime startDate;
    private LocalDateTime endDate;

}
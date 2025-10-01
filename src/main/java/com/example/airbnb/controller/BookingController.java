package com.example.airbnb.controller;

import com.example.airbnb.dto.BookingCreateDTO;
import com.example.airbnb.dto.BookingDTO;
import com.example.airbnb.model.Usuario;
import com.example.airbnb.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/airbnb/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingDTO> createBooking(@RequestBody BookingCreateDTO dto,
                                                    @AuthenticationPrincipal Usuario usuario) {
        BookingDTO bookingDTO = bookingService.create(dto, usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingDTO);
    }

    @GetMapping("/my-bookings")
    public ResponseEntity<List<BookingDTO>> getMyBookings(@AuthenticationPrincipal Usuario usuario) {
        List<BookingDTO> bookings = bookingService.findBookingsByCurrentUser(usuario);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingDTO> getBookingById(@PathVariable Long id) {
        BookingDTO booking = bookingService.findById(id);
        return ResponseEntity.ok(booking);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long id) {
        bookingService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
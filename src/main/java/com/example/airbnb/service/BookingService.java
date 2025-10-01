package com.example.airbnb.service;

import com.example.airbnb.config.Mapper;
import com.example.airbnb.dto.BookingCreateDTO;
import com.example.airbnb.dto.BookingDTO;
import com.example.airbnb.exception.BookingConflictException;
import com.example.airbnb.exception.InvalidBookingException;
import com.example.airbnb.exception.ResourceNotFoundException;
import com.example.airbnb.model.Booking;
import com.example.airbnb.model.House;
import com.example.airbnb.model.Usuario;
import com.example.airbnb.repository.BookingRepository;
import com.example.airbnb.repository.HouseRepository;
import com.example.airbnb.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final HouseRepository houseRepository;
    private final UserRepository userRepository;
    private final Mapper mapper;

    public BookingService(BookingRepository bookingRepository,
                          HouseRepository houseRepository,
                          UserRepository userRepository,
                          Mapper mapper) {
        this.bookingRepository = bookingRepository;
        this.houseRepository = houseRepository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    public BookingDTO create(BookingCreateDTO dto, Authentication authentication) {
        Usuario principal = (Usuario) authentication.getPrincipal();
        String userId = principal.getId();

        Usuario renter = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário com ID '" + userId + "' não encontrado"));

        House house = houseRepository.findById(dto.getHouseId())
                .orElseThrow(() -> new ResourceNotFoundException("Casa não encontrada"));

        validateBookingDates(dto);

        if (bookingRepository.existsOverlappingBooking(dto.getHouseId(), dto.getCheckIn(), dto.getCheckOut())) {
            throw new BookingConflictException("Esta casa já está reservada para as datas selecionadas.");
        }

        Booking booking = mapper.toEntity(dto);
        booking.setHouse(house);
        booking.setRenter(renter);

        bookingRepository.save(booking);
        return mapper.toBookingDTO(booking);
    }

    private void validateBookingDates(BookingCreateDTO dto) {
        if (dto.getCheckIn().isBefore(LocalDate.now())) {
            throw new InvalidBookingException("A data de check-in não pode ser no passado.");
        }
        if (dto.getCheckOut().isBefore(dto.getCheckIn()) || dto.getCheckOut().isEqual(dto.getCheckIn())) {
            throw new InvalidBookingException("A data de check-out deve ser posterior à data de check-in.");
        }
    }

    public List<BookingDTO> findBookingsByCurrentUser(Authentication authentication) {

        Usuario principal = (Usuario) authentication.getPrincipal();
        String userId = principal.getId();

        List<Booking> bookings = bookingRepository.findByRenterId(userId);

        return bookings.stream()
                .map(mapper::toBookingDTO)
                .toList();
    }

    public BookingDTO findById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva não encontrada"));
        return mapper.toBookingDTO(booking);
    }

    public void delete(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva não encontrada"));
        bookingRepository.delete(booking);
    }
}
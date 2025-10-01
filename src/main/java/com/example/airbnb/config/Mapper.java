package com.example.airbnb.config;

import com.example.airbnb.dto.*;
import com.example.airbnb.model.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class Mapper {

    private final ModelMapper mapper;

    public Mapper() {
        this.mapper = new ModelMapper();
    }

    public Usuario toEntity(UserRegisterDTO dto) {
        return mapper.map(dto, Usuario.class);
    }

    public UserResponseDTO toUserDTO(Usuario user) {
        return mapper.map(user, UserResponseDTO.class);
    }

    public House toEntity(HouseCreateDTO dto) {
        return mapper.map(dto, House.class);
    }

    public HouseDTO toHouseDTO(House house) {
        return mapper.map(house, HouseDTO.class);
    }

    public Booking toEntity(BookingCreateDTO dto) {
        Booking booking = mapper.map(dto, Booking.class);
        booking.setId(null);
        return booking;
    }

    public BookingDTO toBookingDTO(Booking booking) {
        BookingDTO dto = mapper.map(booking, BookingDTO.class);
        dto.setId(booking.getId());
        if (booking.getRenter() != null) {
            dto.setUserId(booking.getRenter().getId());
        }
        if (booking.getHouse() != null) {
            dto.setHouseId(booking.getHouse().getId());
        }
        if (booking.getStartDate() != null) {
            dto.setCheckIn(booking.getStartDate());  // ou formatar ISO
        }
        if (booking.getEndDate() != null) {
            dto.setCheckOut(booking.getEndDate());
        }
        return dto;
    }
}

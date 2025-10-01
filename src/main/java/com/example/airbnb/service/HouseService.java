package com.example.airbnb.service;

import com.example.airbnb.config.Mapper;
import com.example.airbnb.dto.HouseCreateDTO;
import com.example.airbnb.dto.HouseDTO;
import com.example.airbnb.exception.ResourceNotFoundException;
import com.example.airbnb.model.House;
import com.example.airbnb.repository.HouseRepository;
import com.example.airbnb.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class HouseService {
    private final HouseRepository houseRepository;
    private final Mapper mapper;


    public HouseService(HouseRepository houseRepository, UserRepository userRepository, Mapper mapper) {
        this.houseRepository = houseRepository;
        this.mapper = mapper;
    }


    public HouseDTO create(HouseCreateDTO dto) {
        House house = mapper.toEntity(dto);
        houseRepository.save(house);
        return mapper.toHouseDTO(house);
    }

    public Page<HouseDTO> findAll(Pageable pageable) {
        Page<House> housePage = houseRepository.findAll(pageable);
        return housePage.map(mapper::toHouseDTO);
    }

    public HouseDTO findById(Long id) {
        House house = houseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Casa não encontrada"));
        return mapper.toHouseDTO(house);
    }

    public HouseDTO update(Long id, HouseCreateDTO dto) {
        House house = houseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Casa não encontrada"));
        house.setTitle(dto.getTitle());
        house.setDescription(dto.getDescription());
        house.setLocation(dto.getLocation());
        house.setPrice(dto.getPrice());

        houseRepository.save(house);
        return mapper.toHouseDTO(house);
    }

    public void delete(Long id) {
        House house = houseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Casa não encontrada"));
        houseRepository.delete(house);
    }
}
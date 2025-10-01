package com.example.airbnb.controller;

import com.example.airbnb.dto.HouseCreateDTO;
import com.example.airbnb.dto.HouseDTO;
import com.example.airbnb.service.HouseService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/airbnb/houses")
public class HouseController {

    private final HouseService houseService;

    public HouseController(HouseService houseService) {
        this.houseService = houseService;
    }

    @PostMapping
    public ResponseEntity<HouseDTO> create(@RequestBody @Valid HouseCreateDTO dto) {
        HouseDTO createdHouse = houseService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdHouse);
    }

    @GetMapping
    public ResponseEntity<Page<HouseDTO>> listAll(Pageable pageable) {
        Page<HouseDTO> housesPage = houseService.findAll(pageable);
        return ResponseEntity.ok(housesPage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HouseDTO> findById(@PathVariable Long id) {
        HouseDTO house = houseService.findById(id);
        return ResponseEntity.ok(house);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HouseDTO> update(@PathVariable Long id, @RequestBody @Valid HouseCreateDTO dto) {
        HouseDTO updatedHouse = houseService.update(id, dto);
        return ResponseEntity.ok(updatedHouse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        houseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
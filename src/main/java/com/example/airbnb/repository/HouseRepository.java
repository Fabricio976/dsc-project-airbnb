package com.example.airbnb.repository;

import com.example.airbnb.model.House;
import org.springframework.data.jpa.repository.JpaRepository;


public interface HouseRepository extends JpaRepository<House, Long> {

}
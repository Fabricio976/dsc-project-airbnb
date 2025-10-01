package com.example.airbnb.dto;

public record AuthRequestDTO(
        String email,
        String password) {}
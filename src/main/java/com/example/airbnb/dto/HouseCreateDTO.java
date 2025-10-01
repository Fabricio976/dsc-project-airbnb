package com.example.airbnb.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HouseCreateDTO {
    @NotBlank(message = "O título não pode ser vazio")
    private String title;
    private String description;
    @NotBlank(message = "Adicione a localização")
    private String location;
    @NotNull
    @Positive
    private Double price;
}
package com.example.airbnb.dto;

import com.example.airbnb.model.enuns.RoleName;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterDTO{
        @NotBlank
        @Email
        private String email;
        @NotBlank
        private String password;
        @NotBlank
        private String cpf;
        @NotBlank
        private String phone;
        private RoleName role;
        @NotBlank
        private String name;
        @NotNull
        private Date birth;
}
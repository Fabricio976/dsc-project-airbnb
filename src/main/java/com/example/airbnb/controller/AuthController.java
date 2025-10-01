package com.example.airbnb.controller;

import com.example.airbnb.dto.AuthRequestDTO;
import com.example.airbnb.dto.AuthResponseDTO;
import com.example.airbnb.dto.UserRegisterDTO;
import com.example.airbnb.dto.UserResponseDTO;
import com.example.airbnb.exception.InvalidCredentialsException;
import com.example.airbnb.model.Usuario;
import com.example.airbnb.model.enuns.RoleName;
import com.example.airbnb.service.UserService;
import com.example.airbnb.service.details.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/airbnb/auth")
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AuthController(UserService userService, AuthenticationManager authenticationManager, TokenService tokenService) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    // inquilino
    @PostMapping("/register/tenant")
    public ResponseEntity<UserResponseDTO> registerTenant(@RequestBody @Valid UserRegisterDTO data) {
        UserResponseDTO newUser = userService.registerTenant(data);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }

    // locador
    @PostMapping("/register/landlord")
    public ResponseEntity<UserResponseDTO> registerLandlord(@RequestBody @Valid UserRegisterDTO data) {
        UserResponseDTO newUser = userService.registerLandlord(data);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody @Valid AuthRequestDTO data) {
        return Optional.of(data)
                .map(d -> new UsernamePasswordAuthenticationToken(d.email(), d.password()))
                .map(authenticationManager::authenticate)
                .map(auth -> {
                    Usuario usuario = (Usuario) auth.getPrincipal();
                    String token = tokenService.generateToken(usuario);
                    return new AuthResponseDTO(token, usuario.getId());
                })
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new InvalidCredentialsException("Erro inesperado no login"));
    }
}
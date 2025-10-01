package com.example.airbnb.service;

import java.util.List;
import java.util.Optional;

import com.example.airbnb.config.Mapper;
import com.example.airbnb.config.SecurityConfigurations;
import com.example.airbnb.dto.UserRegisterDTO;
import com.example.airbnb.dto.UserResponseDTO;
import com.example.airbnb.exception.EmailAlreadyExistsException;
import com.example.airbnb.exception.ResourceNotFoundException;
import com.example.airbnb.model.Role;
import com.example.airbnb.model.Usuario;
import com.example.airbnb.model.enuns.RoleName;
import com.example.airbnb.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final Mapper mapper;
    private final SecurityConfigurations securityConfiguration;

    public UserService(UserRepository userRepository, Mapper mapper, SecurityConfigurations securityConfiguration) {
        this.userRepository = userRepository;
        this.mapper = mapper;
        this.securityConfiguration = securityConfiguration;

    }

    private void checkIfEmailExists(String email) {
        Optional.ofNullable(userRepository.findByEmail(email))
                .ifPresent(user -> {
                    throw new EmailAlreadyExistsException("Email já registrado!");
                });
    }

    public UserResponseDTO registerTenant(UserRegisterDTO data) {
        checkIfEmailExists(data.getEmail());
        Usuario newUser = Usuario.builder()
                .name(data.getName())
                .email(data.getEmail())
                .password(securityConfiguration.passwordEncoder().encode(data.getPassword()))
                .roles(List.of(Role.builder().name(RoleName.ROLE_TENANT).build()))
                .cpf(data.getCpf())
                .birth(data.getBirth())
                .phone(data.getPhone())
                .build();
        userRepository.save(newUser);
        return mapper.toUserDTO(newUser);
    }

    public UserResponseDTO registerLandlord(UserRegisterDTO data) {
        checkIfEmailExists(data.getEmail());
        Usuario newUser = Usuario.builder()
                .name(data.getName())
                .email(data.getEmail())
                .password(securityConfiguration.passwordEncoder().encode(data.getPassword()))
                .roles(List.of(Role.builder().name(RoleName.ROLE_LANDLORD).build()))
                .cpf(data.getCpf())
                .birth(data.getBirth())
                .phone(data.getPhone())
                .build();
        userRepository.save(newUser);
        return mapper.toUserDTO(newUser);
    }

    public List<UserResponseDTO> findAll() {
        return userRepository.findAll().stream()
                .map(mapper::toUserDTO)
                .toList();
    }

    public UserResponseDTO findById(String id) {
        Usuario user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        return mapper.toUserDTO(user);
    }

}
package com.example.airbnb.repository;

import com.example.airbnb.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;


public interface UserRepository extends JpaRepository<Usuario, String> {
    UserDetails findByEmail(String email);

}
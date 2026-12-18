package com.example.auth_service.controller;

import com.example.auth_service.dto.AuthRequestDTO;
import com.example.auth_service.dto.AuthResponseDTO;
import com.example.auth_service.dto.UserDTO;
import com.example.auth_service.service.IServiceAuth;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {
    private final IServiceAuth service;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserDTO register(@Valid @RequestBody AuthRequestDTO dto) {
        return service.register_user(dto);
    }

    @PostMapping("/login")
    public AuthResponseDTO login(@Valid @RequestBody AuthRequestDTO dto) {
        return service.login_user(dto);
    }
}

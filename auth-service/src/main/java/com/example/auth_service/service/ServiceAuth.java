package com.example.auth_service.service;

import com.example.auth_service.dto.AuthRequestDTO;
import com.example.auth_service.dto.AuthResponseDTO;
import com.example.auth_service.dto.UserDTO;
import com.example.auth_service.entity.User;
import com.example.auth_service.mapper.UserMapper;
import com.example.auth_service.repository.UserRepository;
import com.example.auth_service.security.JwtService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
@Service
@AllArgsConstructor
public class ServiceAuth implements IServiceAuth{
    private final UserRepository repository;
    private final UserMapper mapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public UserDTO register_user(AuthRequestDTO dto) {
        if (repository.existsByUsername(dto.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }
        User u = new User();
        u.setUsername(dto.getUsername());
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        u.setRole("USER");   // on ne laisse jamais le client choisir son rôle
        return mapper.toDTO(repository.save(u));
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponseDTO login_user(AuthRequestDTO dto) {
        User u = repository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));
        if (!passwordEncoder.matches(dto.getPassword(), u.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }
        return new AuthResponseDTO(jwtService.generateToken(u), "Bearer", u.getUsername(), u.getRole());
    }
}

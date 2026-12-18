package com.example.auth_service.service;

import com.example.auth_service.dto.AuthRequestDTO;
import com.example.auth_service.dto.AuthResponseDTO;
import com.example.auth_service.dto.UserDTO;

public interface IServiceAuth {
    UserDTO register_user(AuthRequestDTO dto);
    AuthResponseDTO login_user(AuthRequestDTO dto);
}

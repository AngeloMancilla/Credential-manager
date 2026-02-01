package com.credentialmanager.credential_manager.services;
import com.credentialmanager.credential_manager.dto.request.LoginResponseDTO;
import com.credentialmanager.credential_manager.dto.response.RegisterResponseDTO;

public interface AuthService {
    LoginResponseDTO login(String email, String password);

    RegisterResponseDTO register(String email, String password, String name);
}

package com.credentialmanager.credential_manager.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.credentialmanager.credential_manager.dto.request.LoginRequestDTO;
import com.credentialmanager.credential_manager.dto.request.LoginResponseDTO;
import com.credentialmanager.credential_manager.dto.request.RegisterRequestDTO;
import com.credentialmanager.credential_manager.dto.response.RegisterResponseDTO;
import com.credentialmanager.credential_manager.services.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDTO> register(@Valid @RequestBody RegisterRequestDTO request) {

        RegisterResponseDTO response = authService.register(
                request.getEmail(),
                request.getPassword(),
                request.getName()

        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {

        LoginResponseDTO response = authService.login(request.getEmail(), request.getPassword());

        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

}

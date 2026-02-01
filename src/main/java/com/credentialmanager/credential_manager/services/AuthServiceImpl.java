package com.credentialmanager.credential_manager.services;

import org.springframework.stereotype.Service;

import com.credentialmanager.credential_manager.dto.request.LoginResponseDTO;
import com.credentialmanager.credential_manager.dto.response.RegisterResponseDTO;
import com.credentialmanager.credential_manager.exception.BusinessException;
import com.credentialmanager.credential_manager.models.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final JwtService jwtService;

    @Override
    public LoginResponseDTO login(String email, String password) {
        User user = userService.authenticateUser(email, password);

        if (user == null) {
            throw new BusinessException("User not found");
        }

        String token = jwtService.createToken(user.getEmail(), user.getId());

        return LoginResponseDTO.builder()
                .email(user.getEmail())
                .accessToken(token)
                .build();

    }

    @Override
    public RegisterResponseDTO register(String email, String password, String name) {
        userService.register(email, password, name);

        return RegisterResponseDTO.builder()
                .token(jwtService.getToken(email))
                .email(email)
                .name(name)
                .build();

    }

}

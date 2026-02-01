package com.credentialmanager.credential_manager.services;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.credentialmanager.credential_manager.exception.BusinessException;
import com.credentialmanager.credential_manager.exception.InvalidCredentialException;
import com.credentialmanager.credential_manager.models.User;
import com.credentialmanager.credential_manager.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);

    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public User register(String email, String password, String name) {

        if (userRepository.existsByEmail(email)) {
            throw new BusinessException("Email already registered");
        }

        String passwordHash = passwordEncoder.encode(password);

        User user = User.builder()
                .email(email)
                .passwordHash(passwordHash)
                .name(name)
                .build();

        userRepository.save(user);
        return user;
    }

    @Override
    public User authenticateUser(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialException("Invalid credentials"));

        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new InvalidCredentialException("Invalid credentials");
        }

        return user;

    }

}

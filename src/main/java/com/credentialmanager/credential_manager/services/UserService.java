package com.credentialmanager.credential_manager.services;

import java.util.Optional;

import com.credentialmanager.credential_manager.models.User;

public interface UserService {

    User register(String email, String password, String name);

    User authenticateUser(String email, String password);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

}
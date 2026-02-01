package com.credentialmanager.credential_manager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.credentialmanager.credential_manager.dto.request.CreateCredentialRequestDTO;
import com.credentialmanager.credential_manager.dto.response.CredentialResponseDTO;
import com.credentialmanager.credential_manager.dto.response.CursorResponse;
import com.credentialmanager.credential_manager.exception.ResourceNotFoundException;
import com.credentialmanager.credential_manager.models.CredentialStatus;
import com.credentialmanager.credential_manager.models.CredentialType;
import com.credentialmanager.credential_manager.models.User;
import com.credentialmanager.credential_manager.services.CredentialService;
import com.credentialmanager.credential_manager.services.UserService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("api/v1/credentials")
@RequiredArgsConstructor
@Validated
public class CredentialController {

    private final CredentialService credentialService;

    private final UserService userService;

    @PostMapping("")
    public ResponseEntity<CredentialResponseDTO> createCredential(
            @Valid @RequestBody CreateCredentialRequestDTO request) {

        String email = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        User user = userService.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Long userId = user.getId();

        CredentialResponseDTO credential = credentialService.createCredential(userId, request.getIssuer(),
                request.getType(), request.getLicenseNumber());

        return ResponseEntity.status(HttpStatus.CREATED).body(credential);

    }

    @GetMapping("")
    public ResponseEntity<CursorResponse<CredentialResponseDTO>> getCredentials(
            @RequestParam(required = false) CredentialStatus status,
            @RequestParam(required = false) CredentialType type,
            @RequestParam(required = false) Long cursor,
            @RequestParam(defaultValue = "10") int limit) {

        String email = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        User user = userService.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Long userId = user.getId();

        CursorResponse<CredentialResponseDTO> page = credentialService.getCredentials(
                userId,
                Optional.ofNullable(status),
                Optional.ofNullable(type),
                cursor,
                limit);

        return ResponseEntity.ok(page);

    }

    @GetMapping("/{id}")
    public ResponseEntity<CredentialResponseDTO> getCredential(
            @NotNull(message = "Id is required") @PathVariable Long id) {

        CredentialResponseDTO credential = credentialService.getCredentialById(id);

        return ResponseEntity.status(HttpStatus.FOUND).body(credential);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> softCredentialDelete(@PathVariable Long id) {

        CredentialResponseDTO credentialDeleted = credentialService.softDelete(id);

        Map<String, Object> response = new HashMap<>();

        response.put("message", "Credential deleted successfully");
        response.put("Credential", credentialDeleted);

        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

}

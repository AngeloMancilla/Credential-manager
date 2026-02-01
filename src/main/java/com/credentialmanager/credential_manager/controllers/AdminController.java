package com.credentialmanager.credential_manager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RestController;

import com.credentialmanager.credential_manager.dto.request.StatusUpdateRequestDTO;
import com.credentialmanager.credential_manager.services.AdminService;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PutMapping;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/v1/admin")
@Validated
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PutMapping("/credentials/{id}/status")
    public ResponseEntity<Map<String, Object>> updateCredentialStatus(
            @NotNull @PathVariable Long id,
            @Valid @RequestBody StatusUpdateRequestDTO request) {

        Long idUpdated = adminService.updateCredentialStatus(id, request.status);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Updated successfully");
        response.put("Credential ID", idUpdated);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}

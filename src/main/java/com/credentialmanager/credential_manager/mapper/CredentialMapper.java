package com.credentialmanager.credential_manager.mapper;

import org.springframework.stereotype.Component;

import com.credentialmanager.credential_manager.dto.request.CreateCredentialRequestDTO;
import com.credentialmanager.credential_manager.dto.response.CredentialResponseDTO;
import com.credentialmanager.credential_manager.models.Credential;
import com.credentialmanager.credential_manager.models.CredentialStatus;
import com.credentialmanager.credential_manager.models.User;

@Component
public class CredentialMapper {

    public CredentialResponseDTO toDto(Credential credential) {
        return CredentialResponseDTO.builder()
                .id(credential.getId())
                .type(credential.getType())
                .issuer(credential.getIssuer())
                .licenseNumber(credential.getLicenseNumber())
                .expiryDate(credential.getExpiryDate())
                .status(credential.getStatus())
                .build();
    }

    public Credential toEntity(CreateCredentialRequestDTO dto, User user) {
        return Credential.builder()
                .issuer(dto.getIssuer())
                .licenseNumber(dto.getLicenseNumber())
                .status(CredentialStatus.PENDING)
                .type(dto.getType())
                .createdBy(user.getEmail())
                .user(user)
                .build();
    }
}

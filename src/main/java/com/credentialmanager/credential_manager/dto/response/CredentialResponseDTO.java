package com.credentialmanager.credential_manager.dto.response;

import java.time.LocalDate;

import com.credentialmanager.credential_manager.models.CredentialStatus;
import com.credentialmanager.credential_manager.models.CredentialType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder

public class CredentialResponseDTO {

    private Long id;
    private CredentialType type;
    private String issuer;
    private String licenseNumber;
    private LocalDate expiryDate;
    private CredentialStatus status;
}

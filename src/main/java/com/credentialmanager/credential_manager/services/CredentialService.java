package com.credentialmanager.credential_manager.services;

import java.util.Optional;

import com.credentialmanager.credential_manager.dto.response.CredentialResponseDTO;
import com.credentialmanager.credential_manager.dto.response.CursorResponse;
import com.credentialmanager.credential_manager.models.Credential;
import com.credentialmanager.credential_manager.models.CredentialStatus;
import com.credentialmanager.credential_manager.models.CredentialType;

public interface CredentialService {
    CredentialResponseDTO createCredential(Long userId, String issuer, CredentialType type, String licenseNumber);

    CursorResponse<CredentialResponseDTO> getCredentials(Long userId,
            Optional<CredentialStatus> status,
            Optional<CredentialType> type,
            Long cursor,
            int limit);

    CredentialResponseDTO getCredentialById(Long id);

    CredentialResponseDTO softDelete(Long id);

    Credential updateStatus(Long id, CredentialStatus status);

}

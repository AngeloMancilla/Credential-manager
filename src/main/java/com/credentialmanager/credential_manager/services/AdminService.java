package com.credentialmanager.credential_manager.services;

import com.credentialmanager.credential_manager.models.CredentialStatus;

public interface AdminService {
    public Long updateCredentialStatus(Long id, CredentialStatus status);
}

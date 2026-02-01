package com.credentialmanager.credential_manager.services;

import org.springframework.stereotype.Service;

import com.credentialmanager.credential_manager.models.Credential;
import com.credentialmanager.credential_manager.models.CredentialStatus;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final CredentialService credentialService;

    @Transactional
    @Override
    public Long updateCredentialStatus(Long id, CredentialStatus status) {

        Credential credential = credentialService.updateStatus(id, status);

        return credential.getId();

    }

}

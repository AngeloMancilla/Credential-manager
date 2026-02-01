package com.credentialmanager.credential_manager.dto.request;

import com.credentialmanager.credential_manager.models.CredentialStatus;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;

public class StatusUpdateRequestDTO {
    @NotNull
    @JsonProperty("status")
    public CredentialStatus status;
}

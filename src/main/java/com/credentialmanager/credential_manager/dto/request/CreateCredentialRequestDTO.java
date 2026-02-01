package com.credentialmanager.credential_manager.dto.request;

import com.credentialmanager.credential_manager.models.CredentialType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateCredentialRequestDTO {
    @NotBlank(message = "Issuer is required")
    String issuer;

    @NotNull(message = "Credential type is required")
    CredentialType type;

    @NotBlank(message = "License is required")
    String licenseNumber;
}

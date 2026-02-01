package com.credentialmanager.credential_manager.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ErrorResponseDTO {

    private String message;
    private int status;

}

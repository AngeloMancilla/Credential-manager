package com.credentialmanager.credential_manager.specifications;

import java.util.Optional;

import org.springframework.data.jpa.domain.Specification;

import com.credentialmanager.credential_manager.models.Credential;
import com.credentialmanager.credential_manager.models.CredentialStatus;
import com.credentialmanager.credential_manager.models.CredentialType;

public class CredentialSpecifications {

    public static Specification<Credential> userIdEquals(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    public static Specification<Credential> deletedAtIsNull() {
        return (root, query, cb) -> cb.isNull(root.get("deletedAt"));
    }

    public static Specification<Credential> idLessThan(Long cursor) {
        if (cursor == null)
            return null;
        return (root, query, cb) -> cb.lessThan(root.get("id"), cursor);
    }

    public static Specification<Credential> statusEquals(Optional<CredentialStatus> status) {
        return status.map(s -> (Specification<Credential>) (root, query, cb) -> cb.equal(root.get("status"), s))
                .orElse(null);
    }

    public static Specification<Credential> typeEquals(Optional<CredentialType> type) {
        return type.map(t -> (Specification<Credential>) (root, query, cb) -> cb.equal(root.get("type"), t))
                .orElse(null);
    }

}

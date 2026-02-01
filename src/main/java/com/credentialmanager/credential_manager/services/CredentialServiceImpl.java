package com.credentialmanager.credential_manager.services;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.credentialmanager.credential_manager.dto.response.CredentialResponseDTO;
import com.credentialmanager.credential_manager.dto.response.CursorResponse;
import com.credentialmanager.credential_manager.exception.BusinessException;
import com.credentialmanager.credential_manager.exception.ResourceNotFoundException;
import com.credentialmanager.credential_manager.mapper.CredentialMapper;
import com.credentialmanager.credential_manager.models.Credential;
import com.credentialmanager.credential_manager.models.CredentialStatus;
import com.credentialmanager.credential_manager.models.CredentialType;
import com.credentialmanager.credential_manager.models.User;
import com.credentialmanager.credential_manager.repository.CredentialRepository;
import com.credentialmanager.credential_manager.repository.UserRepository;
import com.credentialmanager.credential_manager.specifications.CredentialSpecifications;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CredentialServiceImpl implements CredentialService {

    private final UserRepository userRepository;
    private final CredentialRepository credentialRepository;
    private final CredentialMapper credentialMapper;

    @Override
    public CredentialResponseDTO createCredential(Long userId, String issuer, CredentialType type,
            String licenseNumber) {

        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Credential credential = Credential.builder()
                .issuer(issuer)
                .licenseNumber(licenseNumber)
                .status(CredentialStatus.PENDING)
                .type(type)
                .createdBy(user.getEmail())
                .user(user)
                .build();

        // Check if the user have another credential with the same type
        List<Credential> credentialWithSameType = credentialRepository
                .findByUserIdAndTypeAndStatus(user.getId(), type, CredentialStatus.PENDING);

        if (!credentialWithSameType.isEmpty()) {
            credential.setExpiryDate(LocalDate.now().plusDays(14));
        }

        credentialRepository.save(credential);

        return credentialMapper.toDto(credential);
    }

    @Override
    public CursorResponse<CredentialResponseDTO> getCredentials(Long userId,
            Optional<CredentialStatus> status,
            Optional<CredentialType> type,
            Long cursor,
            int limit) {

        Specification<Credential> spec = Specification.where(CredentialSpecifications.userIdEquals(userId))
                .and(CredentialSpecifications.deletedAtIsNull());

        Specification<Credential> idSpec = CredentialSpecifications.idLessThan(cursor);
        if (idSpec != null)
            spec = spec.and(idSpec);

        Specification<Credential> statusSpec = CredentialSpecifications.statusEquals(status);
        if (statusSpec != null)
            spec = spec.and(statusSpec);

        Specification<Credential> typeSpec = CredentialSpecifications.typeEquals(type);
        if (typeSpec != null)
            spec = spec.and(typeSpec);

        Pageable pageable = PageRequest.of(0, limit + 1, Sort.by("id").descending());

        List<Credential> results = credentialRepository.findAll(spec, pageable).getContent();

        boolean hasNext = results.size() > limit;
        Long nextCursor = null;

        if (hasNext) {
            Credential last = results.get(limit);
            nextCursor = last.getId();
            results = results.subList(0, limit);
        }

        List<CredentialResponseDTO> dtos = results.stream()
                .map(credentialMapper::toDto)
                .collect(Collectors.toList());

        return CursorResponse.<CredentialResponseDTO>builder()
                .data(dtos)
                .nextCursor(nextCursor)
                .hasNext(hasNext)
                .build();

    }

    @Override
    public CredentialResponseDTO getCredentialById(Long id) {

        Credential credential = credentialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Credential nor found"));

        return credentialMapper.toDto(credential);

    }

    @Transactional
    @Override
    public CredentialResponseDTO softDelete(Long id) {

        Credential credential = credentialRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Credential not found"));

        if (credential.getStatus() == CredentialStatus.EXPIRED || credential.getStatus() == CredentialStatus.APPROVED) {
            throw new BusinessException(
                    "Credential can not be deleted, just can if STATUS is PENDING or REJECTED");
        }

        credential.setDeletedAt(LocalDateTime.now());

        return credentialMapper.toDto(credential);

    }

    @Transactional
    public Credential updateStatus(Long id, CredentialStatus newStatus) {

        Credential credential = credentialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Credential not found"));

        if (credential.getStatus() != CredentialStatus.PENDING) {
            throw new BusinessException("Only PENDING credentials can be updated");
        }

        credential.setStatus(newStatus);
        credential.setUpdatedAt(LocalDateTime.now());

        return credential;
    }

}

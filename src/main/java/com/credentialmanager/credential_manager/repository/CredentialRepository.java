package com.credentialmanager.credential_manager.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.credentialmanager.credential_manager.models.Credential;
import com.credentialmanager.credential_manager.models.CredentialStatus;
import com.credentialmanager.credential_manager.models.CredentialType;

@Repository
public interface CredentialRepository extends JpaRepository<Credential, Long>, JpaSpecificationExecutor<Credential> {

    List<Credential> findByStatus(CredentialStatus status);

    List<Credential> findByUserId(Long userId);

    @Query("SELECT c FROM Credential c WHERE c.user.id=:userId AND c.deletedAt IS NULL AND (:cursor IS NULL OR c.id < :cursor) ORDER BY c.id DESC")
    List<Credential> findPage(
            Long userId,
            Long cursor,
            Pageable pageable

    );

    Optional<Credential> findByIdAndDeletedAtIsNull(Long id);

    List<Credential> findByUserIdAndDeletedAtIsNull(Long userId);

    List<Credential> findByUserIdAndTypeAndStatus(Long userId, CredentialType type, CredentialStatus status);

    @Modifying
    @Query("""
                UPDATE Credential c
                SET c.status = 'EXPIRED',
                    c.updatedAt = CURRENT_TIMESTAMP
                WHERE c.status = 'APPROVED'
                  AND c.expiryDate <= :today
                  AND NOT EXISTS (
                      SELECT 1 FROM Credential p
                      WHERE p.user = c.user
                        AND p.type = c.type
                        AND p.status = 'PENDING'
                  )
            """)
    int expireApprovedCredentials(@Param("today") LocalDate today);

}

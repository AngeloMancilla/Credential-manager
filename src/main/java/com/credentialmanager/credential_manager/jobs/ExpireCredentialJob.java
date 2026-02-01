package com.credentialmanager.credential_manager.jobs;

import java.time.LocalDate;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.credentialmanager.credential_manager.repository.CredentialRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;

@Component
@RequiredArgsConstructor
@Slf4j
public class ExpireCredentialJob {

    private final CredentialRepository credentialRepository;

    @Scheduled(cron = "0 0 2 * * ?", zone = "UTC")
    @SchedulerLock(name = "expireCredentialsJob", lockAtLeastFor = "PT5M", lockAtMostFor = "PT14M")
    @Transactional
    public void run() {
        LocalDate today = LocalDate.now();
        int expiredCount = credentialRepository.expireApprovedCredentials(today);
        log.info("ExpireCredentialJob: {} credentials expired on {}", expiredCount, today);

    }
}

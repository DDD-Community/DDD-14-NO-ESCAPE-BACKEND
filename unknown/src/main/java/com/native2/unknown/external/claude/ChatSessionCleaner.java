package com.native2.unknown.external.claude;

import java.time.Instant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.session.SessionService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 만료된 대화 기억 정리 (Session API 는 만료된 세션을 자동으로 지우지 않는다)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ChatSessionCleaner {

    private final SessionService sessionService;

    @Scheduled(fixedDelayString = "PT1H", initialDelayString = "PT1H")
    public void deleteExpired() {
        int removed = sessionService.deleteExpiredSessions(Instant.now());
        if (removed > 0) {
            log.info("Expired chat sessions removed: {}", removed);
        }
    }
}

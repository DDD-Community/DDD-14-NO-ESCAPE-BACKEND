package com.native2.unknown.domain.auth.repository;

import java.time.Duration;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

/**
 * 사용자별 현재 로그인 세션 저장소 (Redis)
 * session:{userId} → sessionId (TTL = RT 만료)
 * 사용자당 세션은 하나라서 새 기기에서 로그인하면 덮어써지고 이전 기기의 토큰은 모두 무효가 된다
 */
@Repository
@RequiredArgsConstructor
public class LoginSessionRepository {

    private static final String KEY_PREFIX = "session:";

    private final StringRedisTemplate redisTemplate;

    @Value("${jwt.refresh-token-expiration}")
    private Duration sessionExpiration;

    public void save(Long userId, String sessionId) {
        redisTemplate.opsForValue().set(key(userId), sessionId, sessionExpiration);
    }

    public boolean isCurrent(Long userId, String sessionId) {
        return Objects.equals(redisTemplate.opsForValue().get(key(userId)), sessionId);
    }

    /**
     * 재발급할 때 세션 만료를 새 RT 만료에 맞춰 연장
     * 값은 덮어쓰지 않아서 그 사이 다른 기기에서 로그인했으면 그쪽 세션이 유지
     */
    public void extend(Long userId) {
        redisTemplate.expire(key(userId), sessionExpiration);
    }

    /**
     * 탈퇴할 때 세션 삭제 (갖고 있던 AT, RT 모두 무효)
     */
    public void delete(Long userId) {
        redisTemplate.delete(key(userId));
    }

    private String key(Long userId) {
        return KEY_PREFIX + userId;
    }
}

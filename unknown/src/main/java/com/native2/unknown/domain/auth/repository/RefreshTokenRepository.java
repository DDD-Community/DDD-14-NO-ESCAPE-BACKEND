package com.native2.unknown.domain.auth.repository;

import java.time.Duration;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

/**
 * Refresh Token 저장소 (Redis)
 * refresh:{token} → {userId}:{sessionId} (TTL = RT 만료)
 */
@Repository
@RequiredArgsConstructor
public class RefreshTokenRepository {

    private static final String TOKEN_KEY_PREFIX = "refresh:";
    private static final String SEPARATOR = ":";

    private final StringRedisTemplate redisTemplate;

    @Value("${jwt.refresh-token-expiration}")
    private Duration refreshTokenExpiration;

    public void save(String token, Long userId, String sessionId) {
        redisTemplate.opsForValue().set(tokenKey(token), userId + SEPARATOR + sessionId, refreshTokenExpiration);
    }

    /**
     * RT 를 꺼내면서 삭제 (한 번만 사용 가능)
     */
    public Optional<Owner> findAndDelete(String token) {
        return Optional.ofNullable(redisTemplate.opsForValue().getAndDelete(tokenKey(token)))
                .map(value -> value.split(SEPARATOR, 2))
                .filter(parts -> parts.length == 2)
                .map(parts -> new Owner(Long.valueOf(parts[0]), parts[1]));
    }

    private String tokenKey(String token) {
        return TOKEN_KEY_PREFIX + token;
    }

    public record Owner(Long userId, String sessionId) {}
}

package com.native2.unknown.domain.auth.repository;

import java.time.Duration;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

/**
 * Refresh Token 저장소 (Redis)
 * refresh:{token} → userId (TTL = RT 만료)
 */
@Repository
@RequiredArgsConstructor
public class RefreshTokenRepository {

    private static final String TOKEN_KEY_PREFIX = "refresh:";

    private final StringRedisTemplate redisTemplate;

    @Value("${jwt.refresh-token-expiration}")
    private Duration refreshTokenExpiration;

    public void save(String token, Long userId) {
        redisTemplate.opsForValue().set(tokenKey(token), String.valueOf(userId), refreshTokenExpiration);
    }

    public Optional<Long> findUserIdAndDelete(String token) {
        return Optional.ofNullable(redisTemplate.opsForValue().getAndDelete(tokenKey(token)))
                .map(Long::valueOf);
    }

    public void delete(String token) {
        redisTemplate.delete(tokenKey(token));
    }

    private String tokenKey(String token) {
        return TOKEN_KEY_PREFIX + token;
    }
}

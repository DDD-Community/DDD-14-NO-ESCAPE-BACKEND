package com.native2.unknown.domain.auth.service;

import com.native2.unknown.domain.auth.repository.RefreshTokenRepository;
import com.native2.unknown.global.security.JwtProvider;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 자체 토큰 발급 (로그인, 재발급에서 같이 사용)
 * AT 는 JWT, RT 는 UUID 로 만들어 Redis 에 저장한다
 */
@Component
@RequiredArgsConstructor
public class TokenIssuer {

    private final JwtProvider jwtProvider;
    private final RefreshTokenRepository refreshTokenRepository;

    public Tokens issue(Long userId) {
        String accessToken = jwtProvider.createAccessToken(userId);
        String refreshToken = UUID.randomUUID().toString();
        refreshTokenRepository.save(refreshToken, userId);
        return new Tokens(accessToken, refreshToken);
    }

    public record Tokens(String accessToken, String refreshToken) {
    }
}

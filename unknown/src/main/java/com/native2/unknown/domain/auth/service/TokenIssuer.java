package com.native2.unknown.domain.auth.service;

import com.native2.unknown.domain.auth.repository.LoginSessionRepository;
import com.native2.unknown.domain.auth.repository.RefreshTokenRepository;
import com.native2.unknown.global.security.JwtProvider;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * AT, RT 발급
 */
@Component
@RequiredArgsConstructor
public class TokenIssuer {

    private final JwtProvider jwtProvider;
    private final RefreshTokenRepository refreshTokenRepository;
    private final LoginSessionRepository loginSessionRepository;

    /**
     * 로그인: 새 세션을 만들어 이전 기기의 세션을 대체
     */
    public Tokens issueNewSession(Long userId) {
        String sessionId = UUID.randomUUID().toString();
        loginSessionRepository.save(userId, sessionId);
        return issue(userId, sessionId);
    }

    /**
     * 재발급: 기존 세션을 유지한 채 토큰만 새로 발급
     */
    public Tokens reissue(Long userId, String sessionId) {
        loginSessionRepository.extend(userId);
        return issue(userId, sessionId);
    }

    private Tokens issue(Long userId, String sessionId) {
        String accessToken = jwtProvider.createAccessToken(userId, sessionId);
        String refreshToken = UUID.randomUUID().toString();
        refreshTokenRepository.save(refreshToken, userId, sessionId);
        return new Tokens(accessToken, refreshToken);
    }

    public record Tokens(String accessToken, String refreshToken) {}
}

package com.native2.unknown.global.security;

import com.native2.unknown.domain.auth.repository.LoginSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

/**
 * AT 의 세션이 현재 로그인 세션인지 확인
 * 다른 기기에서 로그인했으면 AT 가 아직 만료 전이어도 401
 */
@Component
@RequiredArgsConstructor
public class LoginSessionValidator implements OAuth2TokenValidator<Jwt> {

    private static final OAuth2Error INVALID_SESSION =
            new OAuth2Error("invalid_token", "로그인 세션이 만료되었습니다.", null);

    private final LoginSessionRepository loginSessionRepository;

    @Override
    public OAuth2TokenValidatorResult validate(Jwt jwt) {
        String sessionId = jwt.getClaimAsString(JwtProvider.SESSION_ID_CLAIM);
        if (sessionId == null || !loginSessionRepository.isCurrent(Long.valueOf(jwt.getSubject()), sessionId)) {
            return OAuth2TokenValidatorResult.failure(INVALID_SESSION);
        }
        return OAuth2TokenValidatorResult.success();
    }
}

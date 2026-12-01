package com.native2.unknown.external.oauth;

import com.native2.unknown.domain.auth.oauth.SocialTokenVerifier;
import com.native2.unknown.domain.auth.oauth.SocialUserInfo;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import java.util.Collection;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

/**
 * OIDC idToken 공통 검증 (Google, Apple)
 * 서명(JWKS), 만료(exp), 발급자(iss), 대상(aud)을 확인한다
 * 하위 클래스는 제공자별 값(JWKS 주소, iss, client ID)만 넘긴다
 */
@Slf4j
public abstract class OidcTokenVerifier implements SocialTokenVerifier {

    private final JwtDecoder decoder;

    protected OidcTokenVerifier(NimbusJwtDecoder decoder, Set<String> issuers, Collection<String> audiences) {
        decoder.setJwtValidator(new DelegatingOAuth2TokenValidator<>(
                JwtValidators.createDefault(),
                issuerValidator(issuers),
                audienceValidator(audiences)
        ));
        this.decoder = decoder;
    }

    @Override
    public final SocialUserInfo verify(String idToken) {
        Jwt jwt;
        try {
            jwt = decoder.decode(idToken);
        } catch (JwtException e) {
            log.warn("[{}] idToken 검증 실패: {}", loginType(), e.getMessage());
            throw new BusinessException(ErrorCode.INVALID_ID_TOKEN);
        }

        String email = isEmailVerified(jwt) ? jwt.getClaimAsString("email") : null;
        return new SocialUserInfo(loginType(), jwt.getSubject(), email);
    }

    /**
     * 다른 제공자, 다른 서비스가 발급한 토큰을 거른다
     */
    private static OAuth2TokenValidator<Jwt> issuerValidator(Set<String> issuers) {
        return jwt -> {
            String issuer = jwt.getClaimAsString("iss");
            return issuer != null && issuers.contains(issuer)
                    ? OAuth2TokenValidatorResult.success()
                    : failure("허용되지 않은 발급자: " + issuer);
        };
    }

    /**
     * 같은 제공자라도 우리 앱(client ID)에게 발급된 토큰만 허용한다
     * 이 검증이 없으면 다른 서비스용 idToken 으로도 로그인할 수 있다
     */
    private static OAuth2TokenValidator<Jwt> audienceValidator(Collection<String> audiences) {
        return jwt -> jwt.getAudience() != null && jwt.getAudience().stream().anyMatch(audiences::contains)
                ? OAuth2TokenValidatorResult.success()
                : failure("허용되지 않은 대상: " + jwt.getAudience());
    }


    private static boolean isEmailVerified(Jwt jwt) {
        Object value = jwt.getClaim("email_verified");
        return Boolean.TRUE.equals(value) || "true".equals(value);
    }

    private static OAuth2TokenValidatorResult failure(String description) {
        return OAuth2TokenValidatorResult.failure(new OAuth2Error("invalid_token", description, null));
    }
}
